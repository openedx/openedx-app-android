package org.openedx.app.di

import android.content.res.Resources
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module
import org.openedx.app.AppViewModel
import org.openedx.app.MainViewModel
import org.openedx.auth.data.repository.AuthRepository
import org.openedx.auth.domain.interactor.AuthInteractor
import org.openedx.auth.presentation.learningsites.LearningSitesViewModel
import org.openedx.auth.presentation.logistration.LogistrationViewModel
import org.openedx.auth.presentation.restore.RestorePasswordViewModel
import org.openedx.auth.presentation.signin.SignInViewModel
import org.openedx.auth.presentation.signup.SignUpViewModel
import org.openedx.core.Validator
import org.openedx.core.domain.interactor.CalendarInteractor
import org.openedx.core.presentation.dialog.selectorbottomsheet.SelectDialogViewModel
import org.openedx.core.presentation.settings.video.VideoQualityViewModel
import org.openedx.core.repository.CalendarRepository
import org.openedx.course.data.repository.CourseRepository
import org.openedx.course.domain.interactor.CourseInteractor
import org.openedx.course.presentation.assignments.CourseAssignmentViewModel
import org.openedx.course.presentation.container.CourseContainerViewModel
import org.openedx.course.presentation.contenttab.ContentTabViewModel
import org.openedx.course.presentation.dates.CourseDatesViewModel
import org.openedx.course.presentation.handouts.HandoutsViewModel
import org.openedx.course.presentation.home.CourseHomeViewModel
import org.openedx.course.presentation.offline.CourseOfflineViewModel
import org.openedx.course.presentation.outline.CourseContentAllViewModel
import org.openedx.course.presentation.progress.CourseProgressViewModel
import org.openedx.course.presentation.section.CourseSectionViewModel
import org.openedx.course.presentation.unit.container.CourseUnitContainerViewModel
import org.openedx.course.presentation.unit.container.CourseViewMode
import org.openedx.course.presentation.unit.html.HtmlUnitViewModel
import org.openedx.course.presentation.unit.video.BaseVideoViewModel
import org.openedx.course.presentation.unit.video.EncodedVideoUnitViewModel
import org.openedx.course.presentation.unit.video.VideoUnitViewModel
import org.openedx.course.presentation.unit.video.VideoViewModel
import org.openedx.course.presentation.videos.CourseVideoViewModel
import org.openedx.course.settings.download.DownloadQueueViewModel
import org.openedx.courses.presentation.AllEnrolledCoursesViewModel
import org.openedx.courses.presentation.DashboardGalleryViewModel
import org.openedx.dashboard.data.repository.DashboardRepository
import org.openedx.dashboard.domain.interactor.DashboardInteractor
import org.openedx.dashboard.presentation.DashboardListViewModel
import org.openedx.dates.data.repository.DatesRepository
import org.openedx.dates.domain.interactor.DatesInteractor
import org.openedx.dates.presentation.dates.DatesViewModel
import org.openedx.discovery.data.repository.DiscoveryRepository
import org.openedx.discovery.domain.interactor.DiscoveryInteractor
import org.openedx.discovery.presentation.NativeDiscoveryViewModel
import org.openedx.discovery.presentation.WebViewDiscoveryViewModel
import org.openedx.discovery.presentation.detail.CourseDetailsViewModel
import org.openedx.discovery.presentation.info.CourseInfoViewModel
import org.openedx.discovery.presentation.program.ProgramViewModel
import org.openedx.discovery.presentation.search.CourseSearchViewModel
import org.openedx.discussion.data.repository.DiscussionRepository
import org.openedx.discussion.domain.interactor.DiscussionInteractor
import org.openedx.discussion.domain.model.DiscussionComment
import org.openedx.discussion.presentation.comments.DiscussionCommentsViewModel
import org.openedx.discussion.presentation.responses.DiscussionResponsesViewModel
import org.openedx.discussion.presentation.search.DiscussionSearchThreadViewModel
import org.openedx.discussion.presentation.threads.DiscussionAddThreadViewModel
import org.openedx.discussion.presentation.threads.DiscussionThreadsViewModel
import org.openedx.discussion.presentation.topics.DiscussionTopicsViewModel
import org.openedx.downloads.data.repository.DownloadRepository
import org.openedx.downloads.domain.interactor.DownloadInteractor
import org.openedx.downloads.presentation.download.DownloadsViewModel
import org.openedx.foundation.presentation.WindowSize
import org.openedx.learn.presentation.LearnViewModel
import org.openedx.profile.data.repository.ProfileRepository
import org.openedx.profile.domain.interactor.ProfileInteractor
import org.openedx.profile.domain.model.Account
import org.openedx.profile.presentation.anothersaccount.AnothersProfileViewModel
import org.openedx.profile.presentation.calendar.CalendarViewModel
import org.openedx.profile.presentation.calendar.CoursesToSyncViewModel
import org.openedx.profile.presentation.calendar.DisableCalendarSyncDialogViewModel
import org.openedx.profile.presentation.calendar.NewCalendarDialogViewModel
import org.openedx.profile.presentation.delete.DeleteProfileViewModel
import org.openedx.profile.presentation.edit.EditProfileViewModel
import org.openedx.profile.presentation.manageaccount.ManageAccountViewModel
import org.openedx.profile.presentation.profile.ProfileViewModel
import org.openedx.profile.presentation.settings.SettingsViewModel
import org.openedx.profile.presentation.video.VideoSettingsViewModel
import org.openedx.whatsnew.presentation.whatsnew.WhatsNewViewModel

val screenModule = module {

    viewModel {
        AppViewModel(
            config = get(),
            appNotifier = get(),
            preferencesManager = get(),
            sessionManager = get(),
            instanceStore = get(),
            instanceConfigLoader = get(),
            pushRegistrations = get(),
            namespaces = get(),
            legacySessionAdoption = get(),
            analytics = get(),
            deepLinkRouter = get(),
            fileUtil = get(),
            downloadNotifier = get(),
            context = get(),
            resourceManager = get(),
        )
    }
    viewModel { MainViewModel(get(), get(), get(), get(), get()) }

    factory { AuthRepository(get(), get(), get(), get(), get()) }
    factory { AuthInteractor(get()) }
    factory { Validator() }

    viewModel { (courseId: String) ->
        LogistrationViewModel(
            courseId,
            get(),
            get(),
            get(),
            get(),
        )
    }

    val lang = Resources.getSystem().configuration.locales[0].language
    viewModel { (courseId: String?, infoType: String?) ->
        SignInViewModel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            courseId,
            infoType,
            lang,
            get(),
            get(),
        )
    }

    viewModel { (isSwitching: Boolean) ->
        LearningSitesViewModel(
            isSwitching = isSwitching,
            instanceStore = get(),
            preferences = get(),
            sessionManager = get(),
            router = get(),
            config = get(),
            dispatcher = get(named("IODispatcher")),
        )
    }

    viewModel { (courseId: String?, infoType: String?) ->
        SignUpViewModel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            courseId,
            infoType
        )
    }
    viewModel { RestorePasswordViewModel(get(), get(), get(), get()) }

    factory { DashboardRepository(get(), get(), get(), get()) }
    factory { DashboardInteractor(get()) }
    viewModel { DashboardListViewModel(get(), get(), get(), get(), get(), get()) }
    viewModel { (windowSize: WindowSize) ->
        DashboardGalleryViewModel(
            config = get(),
            interactor = get(),
            resourceManager = get(),
            discoveryNotifier = get(),
            networkConnection = get(),
            fileUtil = get(),
            dashboardRouter = get(),
            corePreferences = get(),
            windowSize = windowSize
        )
    }
    viewModel {
        AllEnrolledCoursesViewModel(
            config = get(),
            networkConnection = get(),
            interactor = get(),
            resourceManager = get(),
            discoveryNotifier = get(),
            analytics = get(),
            dashboardRouter = get(),
        )
    }
    viewModel { (openTab: String) ->
        LearnViewModel(openTab, get(), get(), get(), get())
    }

    factory { DiscoveryRepository(get(), get(), get()) }
    factory { DiscoveryInteractor(get()) }
    viewModel { NativeDiscoveryViewModel(get(), get(), get(), get(), get(), get()) }
    viewModel { (querySearch: String) ->
        WebViewDiscoveryViewModel(
            querySearch = querySearch,
            appData = get(),
            config = get(),
            networkConnection = get(),
            corePreferences = get(),
            router = get(),
            analytics = get(),
            resourceManager = get(),
        )
    }

    factory { ProfileRepository(get(), get(), get(), get(), get(), get()) }
    factory { ProfileInteractor(get()) }
    viewModel {
        ProfileViewModel(
            interactor = get(),
            resourceManager = get(),
            notifier = get(),
            analytics = get(),
            profileRouter = get(),
        )
    }
    viewModel { (account: Account) ->
        EditProfileViewModel(
            get(),
            get(),
            get(),
            get(),
            get(),
            account
        )
    }
    viewModel { VideoSettingsViewModel(get(), get(), get(), get(), get()) }
    viewModel { (qualityType: String) ->
        VideoQualityViewModel(
            qualityType,
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel { DeleteProfileViewModel(get(), get(), get(), get(), get()) }
    viewModel { (username: String) -> AnothersProfileViewModel(get(), get(), username) }
    viewModel {
        SettingsViewModel(
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel {
        ManageAccountViewModel(
            interactor = get(),
            resourceManager = get(),
            notifier = get(),
            analytics = get(),
            profileRouter = get(),
        )
    }
    viewModel { CalendarViewModel(get(), get(), get(), get(), get(), get(), get(), get(), get()) }
    viewModel { CoursesToSyncViewModel(get(), get(), get(), get()) }
    viewModel { NewCalendarDialogViewModel(get(), get(), get(), get(), get(), get()) }
    viewModel { DisableCalendarSyncDialogViewModel(get(), get(), get(), get(), get()) }
    factory { CalendarRepository(get(), get(), get()) }
    factory { CalendarInteractor(get()) }

    single { CourseRepository(get(), get(), get(), get(), get(), get(), get()) }
    factory { CourseInteractor(get(), get()) }
    single<org.openedx.core.domain.interactor.CourseInteractor> { get<CourseInteractor>() }

    viewModel { (pathId: String, infoType: String) ->
        CourseInfoViewModel(
            pathId,
            infoType,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String) ->
        CourseDetailsViewModel(
            courseId,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String, courseTitle: String, resumeBlockId: String) ->
        CourseContainerViewModel(
            courseId,
            courseTitle,
            resumeBlockId,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String, courseTitle: String) ->
        CourseContentAllViewModel(
            courseId,
            courseTitle,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String, courseTitle: String) ->
        ContentTabViewModel(
            courseId,
            courseTitle,
            get(),
            get(),
        )
    }
    viewModel { (courseId: String, courseTitle: String) ->
        CourseHomeViewModel(
            courseId,
            courseTitle,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel { (courseId: String) ->
        CourseSectionViewModel(
            courseId,
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String, unitId: String, mode: CourseViewMode) ->
        CourseUnitContainerViewModel(
            courseId,
            unitId,
            mode,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String) ->
        CourseVideoViewModel(
            courseId = courseId,
            config = get(),
            interactor = get(),
            resourceManager = get(),
            networkConnection = get(),
            preferencesManager = get(),
            courseNotifier = get(),
            downloadDialogManager = get(),
            fileUtil = get(),
            courseRouter = get(),
            analytics = get(),
            videoPreviewHelper = get(),
            coreAnalytics = get(),
            downloadDao = get(),
            workerController = get(),
            downloadHelper = get(),
        )
    }
    viewModel { (courseId: String) -> BaseVideoViewModel(courseId, get(), get()) }
    viewModel { (courseId: String) -> VideoViewModel(courseId, get(), get(), get(), get(), get()) }
    viewModel { (courseId: String, videoUrl: String, blockId: String) ->
        VideoUnitViewModel(
            courseId,
            videoUrl,
            blockId,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }
    viewModel { (courseId: String, videoUrl: String, blockId: String) ->
        EncodedVideoUnitViewModel(
            courseId,
            videoUrl,
            blockId,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel { (courseId: String, enrollmentMode: String) ->
        CourseDatesViewModel(
            courseId = courseId,
            enrollmentMode = enrollmentMode,
            courseNotifier = get(),
            interactor = get(),
            courseAnalytics = get(),
            config = get(),
            calendarInteractor = get(),
            calendarNotifier = get(),
            corePreferences = get(),
            courseRouter = get(),
            calendarRouter = get(),
            resourceManager = get(),
        )
    }
    viewModel { (courseId: String, handoutsType: String) ->
        HandoutsViewModel(
            courseId,
            handoutsType,
            config = get(),
            interactor = get(),
            courseAnalytics = get(),
            resourceManager = get(),
        )
    }
    viewModel { CourseSearchViewModel(get(), get(), get(), get(), get()) }
    viewModel { SelectDialogViewModel(get(), get()) }

    single { DiscussionRepository(get(), get(), get()) }
    factory { DiscussionInteractor(get()) }
    viewModel { (courseId: String, courseTitle: String) ->
        DiscussionTopicsViewModel(
            courseId,
            courseTitle,
            interactor = get(),
            resourceManager = get(),
            analytics = get(),
            courseNotifier = get(),
            discussionRouter = get(),
        )
    }
    viewModel { (courseId: String, topicId: String, threadType: String) ->
        DiscussionThreadsViewModel(
            get(),
            get(),
            get(),
            courseId,
            topicId,
            threadType
        )
    }
    viewModel { (thread: org.openedx.discussion.domain.model.Thread) ->
        DiscussionCommentsViewModel(
            get(),
            get(),
            get(),
            thread
        )
    }
    viewModel { (comment: DiscussionComment) ->
        DiscussionResponsesViewModel(
            get(),
            get(),
            get(),
            comment
        )
    }
    viewModel { (courseId: String) -> DiscussionAddThreadViewModel(get(), get(), get(), courseId) }
    viewModel { (courseId: String) ->
        DiscussionSearchThreadViewModel(
            get(),
            get(),
            get(),
            courseId
        )
    }

    viewModel { (courseId: String?, infoType: String?) ->
        WhatsNewViewModel(
            courseId,
            infoType,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
        )
    }

    viewModel { (descendants: List<String>) ->
        DownloadQueueViewModel(
            descendants,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel { (blockId: String, courseId: String) ->
        HtmlUnitViewModel(
            blockId,
            courseId,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }

    viewModel {
        ProgramViewModel(
            appData = get(),
            config = get(),
            networkConnection = get(),
            router = get(),
            notifier = get(),
            edxCookieManager = get(),
            resourceManager = get(),
            interactor = get(),
        )
    }

    viewModel { (courseId: String, courseTitle: String) ->
        CourseOfflineViewModel(
            courseId,
            courseTitle,
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get(),
            get()
        )
    }
    viewModel { (courseId: String) ->
        CourseProgressViewModel(
            courseId,
            get(),
            get(),
            get(),
        )
    }

    single {
        DownloadRepository(
            api = get(),
            corePreferences = get(),
            dao = get(),
            courseDao = get()
        )
    }
    single {
        DownloadInteractor(
            repository = get()
        )
    }
    viewModel {
        DownloadsViewModel(
            downloadsRouter = get(),
            networkConnection = get(),
            interactor = get(),
            downloadDialogManager = get(),
            resourceManager = get(),
            fileUtil = get(),
            config = get(),
            analytics = get(),
            discoveryNotifier = get(),
            courseNotifier = get(),
            router = get(),
            preferencesManager = get(),
            coreAnalytics = get(),
            downloadDao = get(),
            workerController = get(),
            downloadHelper = get(),
        )
    }
    viewModel { (courseId: String) ->
        CourseAssignmentViewModel(
            courseId = courseId,
            interactor = get(),
            courseRouter = get(),
            courseNotifier = get(),
            analytics = get()
        )
    }

    factory {
        DatesRepository(
            api = get(),
            dao = get(),
            preferencesManager = get(),
        )
    }
    factory {
        DatesInteractor(
            repository = get()
        )
    }
    viewModel {
        DatesViewModel(
            datesRouter = get(),
            networkConnection = get(),
            resourceManager = get(),
            datesInteractor = get(),
            corePreferences = get(),
            analytics = get(),
            calendarSyncScheduler = get()
        )
    }
}
