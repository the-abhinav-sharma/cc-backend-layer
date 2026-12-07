package com.abhinav.cc_backend_layer.model;
public enum AttendanceStatus {
    PRESENT,          // Green
    UNPLANNED_LEAVE,  // Red (They took leave)
    PAID_OFF_BY_ME    // Blue/Amber (You gave them an off)
}