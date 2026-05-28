package com.eji1406.ftpserver.basic

import com.eji14.cattycat.navigation.PageNavigation

sealed class Pages(
    identifier: String,
    routeKey: String = identifier,
    holder: PageNavigation.Holder = PageNavigation.Holder.DEFAULT,
    animationStyle: PageNavigation.AnimationStyle = PageNavigation.AnimationStyle.SLIDE
) : PageNavigation.Page(identifier, routeKey, holder, animationStyle) {
    object Home : Pages("Home")
    object Setting : Pages("Setting")
    object Log : Pages("Log")
}