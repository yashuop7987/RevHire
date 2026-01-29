package service;


import com.org.application.dao.JobApplicationDao;
import com.org.application.model.ApplicationStatus;
import com.org.application.model.JobApplication;
import com.org.application.service.JobApplicationService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for JobApplicationService
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("JobApplicationService Tests")
class JobApplicationServiceTest {

    @Mock
    private JobApplicationDao jobApplicationDao;

    @InjectMocks
    private JobApplicationService jobApplicationService;

    private JobApplication testApplication;

    @BeforeEach
    void setUp() {
        testApplication = new JobApplication();
        testApplication.setId(1);
        testApplication.setJobId(100);
        testApplication.setJobSeekerId(50);
        testApplication.setResumeId(10);
        testApplication.setCoverLetter("I am interested in this position");
        testApplication.setStatus(ApplicationStatus.APPLIED);
        testApplication.setAppliedDate("2026-01-25");
    }

    // ==================== APPLY JOB TESTS ====================

    @Test
    @DisplayName("Should apply for job successfully")
    void testApplyJobSuccess() {
        // Arrange
        int jobId = 100;
        int jobSeekerId = 50;
        String coverLetter = "I am interested";
        int resumeId = 10;

        doNothing().when(jobApplicationDao).applyJob(any(JobApplication.class));

        // Act
        jobApplicationService.applyJob(jobId, jobSeekerId, coverLetter, resumeId);

        // Assert
        ArgumentCaptor<JobApplication> captor = ArgumentCaptor.forClass(JobApplication.class);
        verify(jobApplicationDao, times(1)).applyJob(captor.capture());

        JobApplication captured = captor.getValue();
        assertEquals(jobId, captured.getJobId());
        assertEquals(jobSeekerId, captured.getJobSeekerId());
        assertEquals(coverLetter, captured.getCoverLetter());
        assertEquals(resumeId, captured.getResumeId());
        assertEquals("APPLIED", captured.getStatus());
    }

    @Test
    @DisplayName("Should set APPLIED status when applying for job")
    void testApplyJobSetsAppliedStatus() {
        // Arrange
        ArgumentCaptor<JobApplication> captor = ArgumentCaptor.forClass(JobApplication.class);

        // Act
        jobApplicationService.applyJob(1, 2, "cover letter", 3);

        // Assert
        verify(jobApplicationDao).applyJob(captor.capture());
        assertEquals("APPLIED", captor.getValue().getStatus());
    }

    // ==================== UPDATE STATUS TESTS ====================

    @Test
    @DisplayName("Should update application status to SHORTLISTED")
    void testUpdateStatusToShortlisted() {
        // Arrange
        int applicationId = 1;
        String status = ApplicationStatus.SHORTLISTED;
        String comments = "Good candidate";

        doNothing().when(jobApplicationDao).updateApplicationStatus(applicationId, status, comments);

        // Act
        jobApplicationService.updateApplicationStatus(applicationId, status, comments);

        // Assert
        verify(jobApplicationDao, times(1)).updateApplicationStatus(applicationId, status, comments);
    }

    @Test
    @DisplayName("Should update application status to REJECTED")
    void testUpdateStatusToRejected() {
        // Arrange
        int applicationId = 1;
        String status = ApplicationStatus.REJECTED;
        String comments = "Does not meet requirements";

        doNothing().when(jobApplicationDao).updateApplicationStatus(applicationId, status, comments);

        // Act
        jobApplicationService.updateApplicationStatus(applicationId, status, comments);

        // Assert
        verify(jobApplicationDao, times(1)).updateApplicationStatus(applicationId, status, comments);
    }

    // ==================== BULK UPDATE TESTS ====================

    @Test
    @DisplayName("Should bulk update multiple applications to SHORTLISTED")
    void testBulkUpdateToShortlisted() {
        // Arrange
        List<Integer> applicationIds = Arrays.asList(1, 2, 3, 4);
        String status = ApplicationStatus.SHORTLISTED;
        String comments = "Selected for interview";

        doNothing().when(jobApplicationDao).bulkUpdateStatus(applicationIds, status, comments);

        // Act
        jobApplicationService.bulkUpdateStatus(applicationIds, status, comments);

        // Assert
        verify(jobApplicationDao, times(1)).bulkUpdateStatus(applicationIds, status, comments);
    }

    @Test
    @DisplayName("Should bulk update multiple applications to REJECTED")
    void testBulkUpdateToRejected() {
        // Arrange
        List<Integer> applicationIds = Arrays.asList(5, 6, 7);
        String status = ApplicationStatus.REJECTED;
        String comments = "Position filled";

        doNothing().when(jobApplicationDao).bulkUpdateStatus(applicationIds, status, comments);

        // Act
        jobApplicationService.bulkUpdateStatus(applicationIds, status, comments);

        // Assert
        verify(jobApplicationDao, times(1)).bulkUpdateStatus(applicationIds, status, comments);
    }

    @Test
    @DisplayName("Should handle empty application list in bulk update")
    void testBulkUpdateEmptyList() {
        // Arrange
        List<Integer> emptyList = Collections.emptyList();
        String status = ApplicationStatus.SHORTLISTED;
        String comments = "Test";

        // Act
        jobApplicationService.bulkUpdateStatus(emptyList, status, comments);

        // Assert
        verify(jobApplicationDao, times(1)).bulkUpdateStatus(emptyList, status, comments);
    }

    // ==================== GET APPLICANTS TESTS ====================

    @Test
    @DisplayName("Should get applicants by job ID")
    void testGetApplicantsByJobId() {
        // Arrange
        int jobId = 100;
        List<JobApplication> expectedApplications = Arrays.asList(testApplication);
        when(jobApplicationDao.getApplicationsByJobId(jobId)).thenReturn(expectedApplications);

        // Act
        List<JobApplication> result = jobApplicationService.getApplicantsByJobId(jobId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(jobId, result.get(0).getJobId());
        verify(jobApplicationDao, times(1)).getApplicationsByJobId(jobId);
    }

    @Test
    @DisplayName("Should return empty list when no applicants found")
    void testGetApplicantsByJobIdNoApplicants() {
        // Arrange
        int jobId = 999;
        when(jobApplicationDao.getApplicationsByJobId(jobId)).thenReturn(Collections.emptyList());

        // Act
        List<JobApplication> result = jobApplicationService.getApplicantsByJobId(jobId);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    // ==================== SEARCH APPLICANTS TESTS ====================

    @Test
    @DisplayName("Should search applicants with all filters")
    void testSearchApplicantsWithAllFilters() {
        // Arrange
        int jobId = 100;
        String skills = "Java";
        String education = "B.Tech";
        Integer experience = 3;
        String appliedDate = "2026-01-25";

        List<JobApplication> expectedResults = Arrays.asList(testApplication);
        when(jobApplicationDao.searchApplicants(jobId, skills, education, experience, appliedDate))
                .thenReturn(expectedResults);

        // Act
        List<JobApplication> result = jobApplicationService.searchApplicants(
                jobId, skills, education, experience, appliedDate
        );

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(jobApplicationDao, times(1)).searchApplicants(jobId, skills, education, experience, appliedDate);
    }

    @Test
    @DisplayName("Should search applicants with partial filters")
    void testSearchApplicantsPartialFilters() {
        // Arrange
        int jobId = 100;
        String skills = "Python";
        List<JobApplication> expectedResults = Arrays.asList(testApplication);

        when(jobApplicationDao.searchApplicants(jobId, skills, null, null, null))
                .thenReturn(expectedResults);

        // Act
        List<JobApplication> result = jobApplicationService.searchApplicants(
                jobId, skills, null, null, null
        );

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    // ==================== VIEW MY APPLICATIONS TESTS ====================

    @Test
    @DisplayName("Should get applications by job seeker ID")
    void testViewMyApplications() {
        // Arrange
        int jobSeekerId = 50;
        List<JobApplication> expectedApplications = Arrays.asList(testApplication);
        when(jobApplicationDao.getApplicationsByJobSeeker(jobSeekerId)).thenReturn(expectedApplications);

        // Act
        List<JobApplication> result = jobApplicationService.viewMyApplications(jobSeekerId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(jobSeekerId, result.get(0).getJobSeekerId());
        verify(jobApplicationDao, times(1)).getApplicationsByJobSeeker(jobSeekerId);
    }

    // ==================== GET JOB SEEKER ID TESTS ====================

    @Test
    @DisplayName("Should get job seeker ID by application ID")
    void testGetJobSeekerIdByApplicationId() {
        // Arrange
        int applicationId = 1;
        int expectedJobSeekerId = 50;
        when(jobApplicationDao.getJobSeekerIdByApplicationId(applicationId))
                .thenReturn(expectedJobSeekerId);

        // Act
        int result = jobApplicationService.getJobSeekerIdByApplicationId(applicationId);

        // Assert
        assertEquals(expectedJobSeekerId, result);
        verify(jobApplicationDao, times(1)).getJobSeekerIdByApplicationId(applicationId);
    }

    // ==================== WITHDRAW APPLICATION TESTS ====================

    @Test
    @DisplayName("Should withdraw application successfully")
    void testWithdrawApplicationSuccess() {
        // Arrange
        int applicationId = 1;
        when(jobApplicationDao.withdrawApplication(applicationId)).thenReturn(true);

        // Act
        boolean result = jobApplicationService.withdrawApplication(applicationId);

        // Assert
        assertTrue(result);
        verify(jobApplicationDao, times(1)).withdrawApplication(applicationId);
    }

    @Test
    @DisplayName("Should fail to withdraw already withdrawn application")
    void testWithdrawApplicationAlreadyWithdrawn() {
        // Arrange
        int applicationId = 1;
        when(jobApplicationDao.withdrawApplication(applicationId)).thenReturn(false);

        // Act
        boolean result = jobApplicationService.withdrawApplication(applicationId);

        // Assert
        assertFalse(result);
        verify(jobApplicationDao, times(1)).withdrawApplication(applicationId);
    }

    // ==================== INTEGRATION SCENARIOS ====================

    @Test
    @DisplayName("Should handle complete application workflow")
    void testCompleteApplicationWorkflow() {
        // Arrange
        int jobId = 100;
        int jobSeekerId = 50;
        int applicationId = 1;

        // Apply
        doNothing().when(jobApplicationDao).applyJob(any(JobApplication.class));

        // Get applicants
        when(jobApplicationDao.getApplicationsByJobId(jobId))
                .thenReturn(Arrays.asList(testApplication));

        // Update status
        doNothing().when(jobApplicationDao).updateApplicationStatus(
                applicationId, ApplicationStatus.SHORTLISTED, "Good fit"
        );

        // Act
        jobApplicationService.applyJob(jobId, jobSeekerId, "Cover letter", 10);
        List<JobApplication> applicants = jobApplicationService.getApplicantsByJobId(jobId);
        jobApplicationService.updateApplicationStatus(applicationId, ApplicationStatus.SHORTLISTED, "Good fit");

        // Assert
        verify(jobApplicationDao).applyJob(any(JobApplication.class));
        verify(jobApplicationDao).getApplicationsByJobId(jobId);
        verify(jobApplicationDao).updateApplicationStatus(applicationId, ApplicationStatus.SHORTLISTED, "Good fit");
        assertNotNull(applicants);
        assertFalse(applicants.isEmpty());
    }
}