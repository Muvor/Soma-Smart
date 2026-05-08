package com.trevor.somasmart.navigation

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING1 = "onboarding1"
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val FORGOT_PASSWORD = "forgot_password"
    
    // Student Routes
    const val HOME = "home"
    const val BROWSE = "browse"
    const val DOWNLOADS = "downloads"
    
    // Teacher Routes
    const val TEACHER_DASHBOARD = "teacher_dashboard"
    const val UPLOAD = "upload"
    const val MY_PAPERS = "my_papers"
    const val EDIT_PAPER = "edit_paper/{paperId}"
    const val EDIT_PROFILE = "edit_profile"
    
    // Common
    const val PROFILE = "profile"
    const val VIEWER = "viewer/{paperId}"
    
    fun viewer(paperId: String) = "viewer/$paperId"
    fun editPaper(paperId: String) = "edit_paper/$paperId"
}
