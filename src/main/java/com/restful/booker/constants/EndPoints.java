package com.restful.booker.constants;

public class EndPoints {
    //AUTH
        public static final String CREATE_TOKEN = "/auth";

        public static final String CREATE_BOOKING = "/booking";
        public static final String GET_ALL_BOOKING_IDS = "/booking";
        public static final String GET_BOOKING_BY_ID = "/booking/{bookingid}";
        public static final String UPDATE_BOOKING = "/booking/{bookingid}";
        public static final String PARTIAL_UPDATE_BOOKING = "/booking/{bookingid}";
        public static final String DELETE_BOOKING = "/booking/{bookingid}";

        // 🔹 QUERY PARAM KEYS
        public static final String FIRSTNAME_QUERY = "firstname";

    }

