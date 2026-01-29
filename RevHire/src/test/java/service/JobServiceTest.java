package service;

import com.org.application.dao.JobDaoImpl;
import com.org.application.model.Job;
import com.org.application.service.JobService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Date;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for JobService
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("JobService Tests")
class JobServiceTest {

    @Mock
    private JobDaoImpl jobDao;

    @InjectMocks
    private JobService jobService;

    private Job testJob;

    @BeforeEach
    void setUp() {
        testJob = new Job();
        testJob.setId(1);
        testJob.setEmployerId(100);
        testJob.setTitle("Software Engineer");
        testJob.setDescription("Develop and maintain applications");
        testJob.setJobType("Full-time");
        testJob.setSkills("Java, Spring Boot, MySQL");
        testJob.setLocation("Pune");
        testJob.setSalary(800000.0);
        testJob.setExperience(3);
        testJob.setDeadline(Date.valueOf("2026-03-31"));
        testJob.setStatus("OPEN");
        testJob.setCompany_name("Tech Corp");
    }

    // ==================== CREATE JOB TESTS ====================

    @Test
    @DisplayName("Should create job successfully")
    void testCreateJob() {
        // Arrange
        int employerId = 100;
        doNothing().when(jobDao).createJob(testJob, employerId);

        // Act
        jobService.createJob(testJob, employerId);

        // Assert
        verify(jobDao, times(1)).createJob(testJob, employerId);
    }

    @Test
    @DisplayName("Should create job with all fields populated")
    void testCreateJobWithAllFields() {
        // Arrange
        Job newJob = new Job();
        newJob.setTitle("Data Analyst");
        newJob.setCompany_name("Analytics Co");
        int employerId = 50;

        // Act
        jobService.createJob(newJob, employerId);

        // Assert
        verify(jobDao).createJob(argThat(job ->
                job.getTitle().equals("Data Analyst") &&
                        job.getCompany_name().equals("Analytics Co")
        ), eq(employerId));
    }

    // ==================== UPDATE JOB TESTS ====================

    @Test
    @DisplayName("Should update job successfully")
    void testUpdateJob() {
        // Arrange
        testJob.setTitle("Senior Software Engineer");
        testJob.setSalary(1200000.0);

        doNothing().when(jobDao).updateJob(testJob);

        // Act
        jobService.updateJob(testJob);

        // Assert
        verify(jobDao, times(1)).updateJob(testJob);
    }

    // ==================== GET JOBS TESTS ====================

    @Test
    @DisplayName("Should return all jobs for employer")
    void testGetJobsByEmployerId() {
        // Arrange
        int employerId = 100;
        List<Job> expectedJobs = Arrays.asList(testJob);
        when(jobDao.getJobsByEmployerId(employerId)).thenReturn(expectedJobs);

        // Act
        List<Job> result = jobService.getJobsById(employerId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Software Engineer", result.get(0).getTitle());
        verify(jobDao, times(1)).getJobsByEmployerId(employerId);
    }

    @Test
    @DisplayName("Should return empty list when no jobs found")
    void testGetJobsByEmployerIdNoJobs() {
        // Arrange
        int employerId = 999;
        when(jobDao.getJobsByEmployerId(employerId)).thenReturn(Collections.emptyList());

        // Act
        List<Job> result = jobService.getJobsById(employerId);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should get job by job ID")
    void testGetJobByJobId() {
        // Arrange
        int jobId = 1;
        when(jobDao.getJobByJobId(jobId)).thenReturn(testJob);

        // Act
        Job result = jobService.getJobByJobId(jobId);

        // Assert
        assertNotNull(result);
        assertEquals(jobId, result.getId());
        assertEquals("Software Engineer", result.getTitle());
        verify(jobDao, times(1)).getJobByJobId(jobId);
    }

    @Test
    @DisplayName("Should return null when job not found by ID")
    void testGetJobByJobIdNotFound() {
        // Arrange
        int jobId = 999;
        when(jobDao.getJobByJobId(jobId)).thenReturn(null);

        // Act
        Job result = jobService.getJobByJobId(jobId);

        // Assert
        assertNull(result);
    }

    // ==================== SEARCH JOBS TESTS ====================

    @Test
    @DisplayName("Should search jobs by name")
    void testSearchJobsByName() {
        // Arrange
        String jobName = "Engineer";
        List<Job> expectedJobs = Arrays.asList(testJob);
        when(jobDao.getJobsByName(jobName)).thenReturn(expectedJobs);

        // Act
        List<Job> result = jobService.getJob(jobName);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).getTitle().contains("Engineer"));
    }

    @Test
    @DisplayName("Should search jobs by location")
    void testSearchJobsByLocation() {
        // Arrange
        String location = "Pune";
        List<Job> expectedJobs = Arrays.asList(testJob);
        when(jobDao.searchJobsByLocation(location)).thenReturn(expectedJobs);

        // Act
        List<Job> result = jobService.getJobByLocation(location);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(location, result.get(0).getLocation());
        verify(jobDao, times(1)).searchJobsByLocation(location);
    }

    @Test
    @DisplayName("Should search jobs by experience")
    void testSearchJobsByExperience() {
        // Arrange
        int experience = 3;
        List<Job> expectedJobs = Arrays.asList(testJob);
        when(jobDao.searchJobsByExperience(experience)).thenReturn(expectedJobs);

        // Act
        List<Job> result = jobService.searchJobsByExperience(experience);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(experience, result.get(0).getExperience());
    }

    @Test
    @DisplayName("Should search jobs by company name")
    void testSearchJobsByCompanyName() {
        // Arrange
        String companyName = "Tech Corp";
        List<Job> expectedJobs = Arrays.asList(testJob);
        when(jobDao.searchJobsByCompanyName(companyName)).thenReturn(expectedJobs);

        // Act
        List<Job> result = jobService.searchJobsByCompanyName(companyName);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(companyName, result.get(0).getCompany_name());
    }

    // ==================== CLOSE/OPEN JOB TESTS ====================

    @Test
    @DisplayName("Should close job successfully")
    void testCloseJob() {
        // Arrange
        int jobId = 1;
        String status = "CLOSED";
        doNothing().when(jobDao).closeOpenJob(jobId, status);

        // Act
        jobService.closeOpenJob(jobId, status);

        // Assert
        verify(jobDao, times(1)).closeOpenJob(jobId, status);
    }

    @Test
    @DisplayName("Should open job successfully")
    void testOpenJob() {
        // Arrange
        int jobId = 1;
        String status = "OPEN";
        doNothing().when(jobDao).closeOpenJob(jobId, status);

        // Act
        jobService.closeOpenJob(jobId, status);

        // Assert
        verify(jobDao, times(1)).closeOpenJob(jobId, status);
    }

    // ==================== DELETE JOB TESTS ====================

    @Test
    @DisplayName("Should delete job by ID")
    void testDeleteJobById() {
        // Arrange
        int jobId = 1;
        doNothing().when(jobDao).deleteJobByJobId(jobId);

        // Act
        jobService.deleteJobById(jobId);

        // Assert
        verify(jobDao, times(1)).deleteJobByJobId(jobId);
    }

    // ==================== VIEW ALL JOBS TESTS ====================

    @Test
    @DisplayName("Should return all jobs")
    void testViewAllJobs() {
        // Arrange
        Job job2 = new Job();
        job2.setId(2);
        job2.setTitle("Data Analyst");

        List<Job> expectedJobs = Arrays.asList(testJob, job2);
        when(jobDao.getJobs()).thenReturn(expectedJobs);

        // Act
        List<Job> result = jobService.viewJobs();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(jobDao, times(1)).getJobs();
    }

    // ==================== GET EMPLOYER ID TESTS ====================

    @Test
    @DisplayName("Should get employer ID by job ID")
    void testGetEmployerIdByJobId() {
        // Arrange
        int jobId = 1;
        int expectedEmployerId = 100;
        when(jobDao.getEmployerIdByJobId(jobId)).thenReturn(expectedEmployerId);

        // Act
        int result = jobService.getEmployerIdByJobId(jobId);

        // Assert
        assertEquals(expectedEmployerId, result);
        verify(jobDao, times(1)).getEmployerIdByJobId(jobId);
    }

    // ==================== INTEGRATION SCENARIOS ====================

    @Test
    @DisplayName("Should handle complete job lifecycle")
    void testCompleteJobLifecycle() {
        // Arrange
        int employerId = 100;
        int jobId = 1;

        // Create
        doNothing().when(jobDao).createJob(any(Job.class), eq(employerId));

        // Update
        doNothing().when(jobDao).updateJob(any(Job.class));

        // Close
        doNothing().when(jobDao).closeOpenJob(jobId, "CLOSED");

        // Delete
        doNothing().when(jobDao).deleteJobByJobId(jobId);

        // Act
        jobService.createJob(testJob, employerId);
        jobService.updateJob(testJob);
        jobService.closeOpenJob(jobId, "CLOSED");
        jobService.deleteJobById(jobId);

        // Assert
        verify(jobDao).createJob(any(Job.class), eq(employerId));
        verify(jobDao).updateJob(any(Job.class));
        verify(jobDao).closeOpenJob(jobId, "CLOSED");
        verify(jobDao).deleteJobByJobId(jobId);
    }
}