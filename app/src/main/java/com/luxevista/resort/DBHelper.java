package com.luxevista.resort;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "LuxeVista.db";
    private static final int DATABASE_VERSION = 7;

    // User table and columns
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_FULLNAME = "fullname";
    public static final String COLUMN_PHONE = "phone";

    // NEW: User preferences columns
    public static final String COLUMN_PREFERRED_ROOM_TYPE = "preferred_room_type";
    public static final String COLUMN_PREFERRED_SERVICE_TYPE = "preferred_service_type";
    public static final String COLUMN_TRAVEL_DATES = "travel_dates";
    public static final String COLUMN_SPECIAL_REQUESTS = "special_requests";

    // Room bookings table
    public static final String TABLE_ROOM_BOOKINGS = "room_bookings";
    public static final String COLUMN_BOOKING_ID = "booking_id";
    public static final String COLUMN_ROOM_TYPE = "room_type";
    public static final String COLUMN_CHECK_IN = "check_in";
    public static final String COLUMN_CHECK_OUT = "check_out";
    public static final String COLUMN_GUESTS = "guests";
    public static final String COLUMN_TOTAL_PRICE = "total_price";
    public static final String COLUMN_STATUS = "status";

    // Rooms table
    public static final String TABLE_ROOMS = "rooms";
    public static final String COLUMN_ROOM_ID = "room_id";
    public static final String COLUMN_ROOM_NAME = "room_name";
    public static final String COLUMN_ROOM_DESCRIPTION = "description";
    public static final String COLUMN_ROOM_PRICE = "price_per_night";
    public static final String COLUMN_ROOM_CAPACITY = "capacity";
    public static final String COLUMN_ROOM_IMAGE = "image_resource";
    public static final String COLUMN_ROOM_FEATURES = "features";
    public static final String COLUMN_IS_AVAILABLE = "is_available";

    // Services table
    public static final String TABLE_SERVICES = "services";
    public static final String COLUMN_SERVICE_ID = "service_id";
    public static final String COLUMN_SERVICE_NAME = "service_name";
    public static final String COLUMN_SERVICE_TYPE = "service_type";
    public static final String COLUMN_SERVICE_DESCRIPTION = "service_description";
    public static final String COLUMN_SERVICE_PRICE = "service_price";
    public static final String COLUMN_SERVICE_DURATION = "service_duration";
    public static final String COLUMN_SERVICE_IMAGE = "service_image";

    // Service bookings table
    public static final String TABLE_SERVICE_BOOKINGS = "service_bookings";
    public static final String COLUMN_SERVICE_BOOKING_ID = "service_booking_id";
    public static final String COLUMN_SERVICE_BOOKING_DATE = "booking_date";
    public static final String COLUMN_SERVICE_BOOKING_TIME = "booking_time";
    public static final String COLUMN_SERVICE_GUEST_COUNT = "guest_count";

    // Offers table
    public static final String TABLE_OFFERS = "offers";
    public static final String COLUMN_OFFER_ID = "offer_id";
    public static final String COLUMN_OFFER_TITLE = "offer_title";
    public static final String COLUMN_OFFER_DESCRIPTION = "offer_description";
    public static final String COLUMN_OFFER_DISCOUNT = "offer_discount";
    public static final String COLUMN_OFFER_VALID_UNTIL = "valid_until";
    public static final String COLUMN_OFFER_IMAGE = "offer_image";
    public static final String COLUMN_OFFER_CODE = "offer_code";

    // Attractions table
    public static final String TABLE_ATTRACTIONS = "attractions";
    public static final String COLUMN_ATTRACTION_ID = "attraction_id";
    public static final String COLUMN_ATTRACTION_NAME = "attraction_name";
    public static final String COLUMN_ATTRACTION_DESCRIPTION = "attraction_description";
    public static final String COLUMN_ATTRACTION_DISTANCE = "distance";
    public static final String COLUMN_ATTRACTION_PRICE = "attraction_price";
    public static final String COLUMN_ATTRACTION_IMAGE = "attraction_image";
    public static final String COLUMN_ATTRACTION_TYPE = "attraction_type";
    public static final String COLUMN_ATTRACTION_LOCATION = "location";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create users table with new preference columns
        String createUserTable = "CREATE TABLE " + TABLE_USERS + "(" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_EMAIL + " TEXT UNIQUE," +
                COLUMN_PASSWORD + " TEXT," +
                COLUMN_FULLNAME + " TEXT," +
                COLUMN_PHONE + " TEXT," +
                COLUMN_PREFERRED_ROOM_TYPE + " TEXT DEFAULT 'Suite'," +
                COLUMN_PREFERRED_SERVICE_TYPE + " TEXT DEFAULT 'Spa'," +
                COLUMN_TRAVEL_DATES + " TEXT," +
                COLUMN_SPECIAL_REQUESTS + " TEXT" + ")";
        db.execSQL(createUserTable);

        // Create other tables (unchanged)
        String createRoomBookingsTable = "CREATE TABLE " + TABLE_ROOM_BOOKINGS + "(" +
                COLUMN_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_EMAIL + " TEXT," +
                COLUMN_ROOM_TYPE + " TEXT," +
                COLUMN_CHECK_IN + " TEXT," +
                COLUMN_CHECK_OUT + " TEXT," +
                COLUMN_GUESTS + " INTEGER," +
                COLUMN_TOTAL_PRICE + " REAL," +
                COLUMN_STATUS + " TEXT DEFAULT 'Confirmed'," +
                "FOREIGN KEY(" + COLUMN_EMAIL + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_EMAIL + ")" + ")";
        db.execSQL(createRoomBookingsTable);

        String createRoomsTable = "CREATE TABLE " + TABLE_ROOMS + "(" +
                COLUMN_ROOM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_ROOM_NAME + " TEXT," +
                COLUMN_ROOM_TYPE + " TEXT," +
                COLUMN_ROOM_DESCRIPTION + " TEXT," +
                COLUMN_ROOM_PRICE + " REAL," +
                COLUMN_ROOM_CAPACITY + " INTEGER," +
                COLUMN_ROOM_IMAGE + " INTEGER," +
                COLUMN_ROOM_FEATURES + " TEXT," +
                COLUMN_IS_AVAILABLE + " INTEGER DEFAULT 1" + ")";
        db.execSQL(createRoomsTable);

        String createServicesTable = "CREATE TABLE " + TABLE_SERVICES + "(" +
                COLUMN_SERVICE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_SERVICE_NAME + " TEXT," +
                COLUMN_SERVICE_TYPE + " TEXT," +
                COLUMN_SERVICE_DESCRIPTION + " TEXT," +
                COLUMN_SERVICE_PRICE + " REAL," +
                COLUMN_SERVICE_DURATION + " TEXT," +
                COLUMN_SERVICE_IMAGE + " INTEGER" + ")";
        db.execSQL(createServicesTable);

        String createServiceBookingsTable = "CREATE TABLE " + TABLE_SERVICE_BOOKINGS + "(" +
                COLUMN_SERVICE_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_EMAIL + " TEXT," +
                COLUMN_SERVICE_NAME + " TEXT," +
                COLUMN_SERVICE_BOOKING_DATE + " TEXT," +
                COLUMN_SERVICE_BOOKING_TIME + " TEXT," +
                COLUMN_SERVICE_GUEST_COUNT + " INTEGER," +
                COLUMN_TOTAL_PRICE + " REAL," +
                COLUMN_STATUS + " TEXT DEFAULT 'Confirmed'," +
                "FOREIGN KEY(" + COLUMN_EMAIL + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_EMAIL + ")" + ")";
        db.execSQL(createServiceBookingsTable);

        String createOffersTable = "CREATE TABLE " + TABLE_OFFERS + "(" +
                COLUMN_OFFER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_OFFER_TITLE + " TEXT," +
                COLUMN_OFFER_DESCRIPTION + " TEXT," +
                COLUMN_OFFER_DISCOUNT + " REAL," +
                COLUMN_OFFER_VALID_UNTIL + " TEXT," +
                COLUMN_OFFER_IMAGE + " INTEGER," +
                COLUMN_OFFER_CODE + " TEXT" + ")";
        db.execSQL(createOffersTable);

        String createAttractionsTable = "CREATE TABLE " + TABLE_ATTRACTIONS + "(" +
                COLUMN_ATTRACTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_ATTRACTION_NAME + " TEXT," +
                COLUMN_ATTRACTION_DESCRIPTION + " TEXT," +
                COLUMN_ATTRACTION_DISTANCE + " REAL," +
                COLUMN_ATTRACTION_PRICE + " REAL," +
                COLUMN_ATTRACTION_IMAGE + " INTEGER," +
                COLUMN_ATTRACTION_TYPE + " TEXT," +
                COLUMN_ATTRACTION_LOCATION + " TEXT" + ")";
        db.execSQL(createAttractionsTable);

        // Insert sample data
        insertSampleRooms(db);
        insertSampleServices(db);
        insertSampleOffers(db);
        insertSampleAttractions(db);
    }

    private void insertSampleRooms(SQLiteDatabase db) {
        ContentValues values1 = new ContentValues();
        values1.put(COLUMN_ROOM_NAME, "Ocean View Suite");
        values1.put(COLUMN_ROOM_TYPE, "Suite");
        values1.put(COLUMN_ROOM_DESCRIPTION, "Luxurious suite with breathtaking ocean views, king-sized bed, and private balcony.");
        values1.put(COLUMN_ROOM_PRICE, 299.99);
        values1.put(COLUMN_ROOM_CAPACITY, 2);
        values1.put(COLUMN_ROOM_IMAGE, R.drawable.room_ocean_view);
        values1.put(COLUMN_ROOM_FEATURES, "Ocean View, Balcony, King Bed, Mini Bar, Free WiFi");
        db.insert(TABLE_ROOMS, null, values1);

        ContentValues values2 = new ContentValues();
        values2.put(COLUMN_ROOM_NAME, "Deluxe Room");
        values2.put(COLUMN_ROOM_TYPE, "Deluxe");
        values2.put(COLUMN_ROOM_DESCRIPTION, "Spacious deluxe room with comfortable queen bed and modern amenities.");
        values2.put(COLUMN_ROOM_PRICE, 199.99);
        values2.put(COLUMN_ROOM_CAPACITY, 2);
        values2.put(COLUMN_ROOM_IMAGE, R.drawable.deluxe);
        values2.put(COLUMN_ROOM_FEATURES, "City View, Queen Bed, Work Desk, Free WiFi, Air Conditioning");
        db.insert(TABLE_ROOMS, null, values2);

        ContentValues values3 = new ContentValues();
        values3.put(COLUMN_ROOM_NAME, "Family Suite");
        values3.put(COLUMN_ROOM_TYPE, "Suite");
        values3.put(COLUMN_ROOM_DESCRIPTION, "Perfect for families with separate bedrooms and living area.");
        values3.put(COLUMN_ROOM_PRICE, 349.99);
        values3.put(COLUMN_ROOM_CAPACITY, 4);
        values3.put(COLUMN_ROOM_IMAGE, R.drawable.room_family);
        values3.put(COLUMN_ROOM_FEATURES, "Two Bedrooms, Living Area, Kitchenette, Free WiFi, Family Friendly");
        db.insert(TABLE_ROOMS, null, values3);

        ContentValues values4 = new ContentValues();
        values4.put(COLUMN_ROOM_NAME, "Presidential Suite");
        values4.put(COLUMN_ROOM_TYPE, "Suite");
        values4.put(COLUMN_ROOM_DESCRIPTION, "The ultimate luxury experience with panoramic views and premium amenities.");
        values4.put(COLUMN_ROOM_PRICE, 599.99);
        values4.put(COLUMN_ROOM_CAPACITY, 3);
        values4.put(COLUMN_ROOM_IMAGE, R.drawable.room_presidential);
        values4.put(COLUMN_ROOM_FEATURES, "Panoramic View, Private Jacuzzi, Butler Service, Premium Amenities");
        db.insert(TABLE_ROOMS, null, values4);
    }

    private void insertSampleServices(SQLiteDatabase db) {
        ContentValues spa1 = new ContentValues();
        spa1.put(COLUMN_SERVICE_NAME, "Luxury Spa Treatment");
        spa1.put(COLUMN_SERVICE_TYPE, "Spa");
        spa1.put(COLUMN_SERVICE_DESCRIPTION, "Relaxing full-body massage with essential oils and aromatherapy");
        spa1.put(COLUMN_SERVICE_PRICE, 120.00);
        spa1.put(COLUMN_SERVICE_DURATION, "90 minutes");
        spa1.put(COLUMN_SERVICE_IMAGE, R.drawable.service_spa);
        db.insert(TABLE_SERVICES, null, spa1);

        ContentValues spa2 = new ContentValues();
        spa2.put(COLUMN_SERVICE_NAME, "Couples Massage");
        spa2.put(COLUMN_SERVICE_TYPE, "Spa");
        spa2.put(COLUMN_SERVICE_DESCRIPTION, "Romantic side-by-side massage experience for couples");
        spa2.put(COLUMN_SERVICE_PRICE, 200.00);
        spa2.put(COLUMN_SERVICE_DURATION, "120 minutes");
        spa2.put(COLUMN_SERVICE_IMAGE, R.drawable.service_couples);
        db.insert(TABLE_SERVICES, null, spa2);

        ContentValues dining1 = new ContentValues();
        dining1.put(COLUMN_SERVICE_NAME, "Beachfront Dinner");
        dining1.put(COLUMN_SERVICE_TYPE, "Dining");
        dining1.put(COLUMN_SERVICE_DESCRIPTION, "Private romantic dinner on the beach with personalized menu");
        dining1.put(COLUMN_SERVICE_PRICE, 150.00);
        dining1.put(COLUMN_SERVICE_DURATION, "2 hours");
        dining1.put(COLUMN_SERVICE_IMAGE, R.drawable.service_dining);
        db.insert(TABLE_SERVICES, null, dining1);

        ContentValues cabana1 = new ContentValues();
        cabana1.put(COLUMN_SERVICE_NAME, "Premium Pool Cabana");
        cabana1.put(COLUMN_SERVICE_TYPE, "Cabana");
        cabana1.put(COLUMN_SERVICE_DESCRIPTION, "Private cabana with butler service, refreshments and luxury amenities");
        cabana1.put(COLUMN_SERVICE_PRICE, 250.00);
        cabana1.put(COLUMN_SERVICE_DURATION, "Full day");
        cabana1.put(COLUMN_SERVICE_IMAGE, R.drawable.service_cabana);
        db.insert(TABLE_SERVICES, null, cabana1);

        ContentValues tour1 = new ContentValues();
        tour1.put(COLUMN_SERVICE_NAME, "Sunset Beach Tour");
        tour1.put(COLUMN_SERVICE_TYPE, "Beach Tour");
        tour1.put(COLUMN_SERVICE_DESCRIPTION, "Guided tour along the pristine beaches with sunset viewing");
        tour1.put(COLUMN_SERVICE_PRICE, 75.00);
        tour1.put(COLUMN_SERVICE_DURATION, "3 hours");
        tour1.put(COLUMN_SERVICE_IMAGE, R.drawable.service_tour);
        db.insert(TABLE_SERVICES, null, tour1);
    }

    // NEW: Insert sample offers
    private void insertSampleOffers(SQLiteDatabase db) {
        ContentValues offer1 = new ContentValues();
        offer1.put(COLUMN_OFFER_TITLE, "Summer Special");
        offer1.put(COLUMN_OFFER_DESCRIPTION, "Get 25% off on all suite bookings for summer season");
        offer1.put(COLUMN_OFFER_DISCOUNT, 25.0);
        offer1.put(COLUMN_OFFER_VALID_UNTIL, "2024-08-31");
        offer1.put(COLUMN_OFFER_IMAGE, R.drawable.offer_summer);
        offer1.put(COLUMN_OFFER_CODE, "SUMMER25");
        db.insert(TABLE_OFFERS, null, offer1);

        ContentValues offer2 = new ContentValues();
        offer2.put(COLUMN_OFFER_TITLE, "Couples Package");
        offer2.put(COLUMN_OFFER_DESCRIPTION, "Special romantic package with champagne and couples massage included");
        offer2.put(COLUMN_OFFER_DISCOUNT, 30.0);
        offer2.put(COLUMN_OFFER_VALID_UNTIL, "2024-12-31");
        offer2.put(COLUMN_OFFER_IMAGE, R.drawable.offer_couples);
        offer2.put(COLUMN_OFFER_CODE, "HONEY30");
        db.insert(TABLE_OFFERS, null, offer2);

        ContentValues offer3 = new ContentValues();
        offer3.put(COLUMN_OFFER_TITLE, "Early Bird Discount");
        offer3.put(COLUMN_OFFER_DESCRIPTION, "Book 60 days in advance and get 15% off on any room");
        offer3.put(COLUMN_OFFER_DISCOUNT, 15.0);
        offer3.put(COLUMN_OFFER_VALID_UNTIL, "2024-11-30");
        offer3.put(COLUMN_OFFER_IMAGE, R.drawable.offer_early_bird);
        offer3.put(COLUMN_OFFER_CODE, "EARLY15");
        db.insert(TABLE_OFFERS, null, offer3);
    }

    // NEW: Insert sample attractions
    private void insertSampleAttractions(SQLiteDatabase db) {
        ContentValues attr1 = new ContentValues();
        attr1.put(COLUMN_ATTRACTION_NAME, "Crystal Beach");
        attr1.put(COLUMN_ATTRACTION_DESCRIPTION, "Pristine white sand beach with crystal clear waters, perfect for swimming and sunbathing");
        attr1.put(COLUMN_ATTRACTION_DISTANCE, 2.5);
        attr1.put(COLUMN_ATTRACTION_PRICE, 0.0);
        attr1.put(COLUMN_ATTRACTION_IMAGE, R.drawable.attraction_beach);
        attr1.put(COLUMN_ATTRACTION_TYPE, "Beach");
        attr1.put(COLUMN_ATTRACTION_LOCATION, "2.5km from resort");
        db.insert(TABLE_ATTRACTIONS, null, attr1);

        ContentValues attr2 = new ContentValues();
        attr2.put(COLUMN_ATTRACTION_NAME, "Sunset Point");
        attr2.put(COLUMN_ATTRACTION_DESCRIPTION, "Breathtaking viewpoint offering panoramic sunset views over the ocean");
        attr2.put(COLUMN_ATTRACTION_DISTANCE, 5.0);
        attr2.put(COLUMN_ATTRACTION_PRICE, 10.0);
        attr2.put(COLUMN_ATTRACTION_IMAGE, R.drawable.attraction_sunset);
        attr2.put(COLUMN_ATTRACTION_TYPE, "Viewpoint");
        attr2.put(COLUMN_ATTRACTION_LOCATION, "5km from resort");
        db.insert(TABLE_ATTRACTIONS, null, attr2);

        ContentValues attr3 = new ContentValues();
        attr3.put(COLUMN_ATTRACTION_NAME, "Marine Sanctuary");
        attr3.put(COLUMN_ATTRACTION_DESCRIPTION, "Protected marine area perfect for snorkeling and diving with colorful coral reefs");
        attr3.put(COLUMN_ATTRACTION_DISTANCE, 8.0);
        attr3.put(COLUMN_ATTRACTION_PRICE, 25.0);
        attr3.put(COLUMN_ATTRACTION_IMAGE, R.drawable.attraction_marine);
        attr3.put(COLUMN_ATTRACTION_TYPE, "Marine Park");
        attr3.put(COLUMN_ATTRACTION_LOCATION, "8km from resort");
        db.insert(TABLE_ATTRACTIONS, null, attr3);

        ContentValues attr4 = new ContentValues();
        attr4.put(COLUMN_ATTRACTION_NAME, "Rainforest Trail");
        attr4.put(COLUMN_ATTRACTION_DESCRIPTION, "Guided hiking trail through lush tropical rainforest with exotic wildlife");
        attr4.put(COLUMN_ATTRACTION_DISTANCE, 12.0);
        attr4.put(COLUMN_ATTRACTION_PRICE, 15.0);
        attr4.put(COLUMN_ATTRACTION_IMAGE, R.drawable.attraction_rainforest);
        attr4.put(COLUMN_ATTRACTION_TYPE, "Hiking");
        attr4.put(COLUMN_ATTRACTION_LOCATION, "12km from resort");
        db.insert(TABLE_ATTRACTIONS, null, attr4);

        ContentValues attr5 = new ContentValues();
        attr5.put(COLUMN_ATTRACTION_NAME, "Local Market");
        attr5.put(COLUMN_ATTRACTION_DESCRIPTION, "Traditional market offering local crafts, souvenirs, and fresh tropical fruits");
        attr5.put(COLUMN_ATTRACTION_DISTANCE, 3.0);
        attr5.put(COLUMN_ATTRACTION_PRICE, 0.0);
        attr5.put(COLUMN_ATTRACTION_IMAGE, R.drawable.attraction_market);
        attr5.put(COLUMN_ATTRACTION_TYPE, "Shopping");
        attr5.put(COLUMN_ATTRACTION_LOCATION, "3km from resort");
        db.insert(TABLE_ATTRACTIONS, null, attr5);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 7) {
            // Add new columns to users table for version 7
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COLUMN_PREFERRED_ROOM_TYPE + " TEXT DEFAULT 'Suite'");
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COLUMN_PREFERRED_SERVICE_TYPE + " TEXT DEFAULT 'Spa'");
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COLUMN_TRAVEL_DATES + " TEXT");
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COLUMN_SPECIAL_REQUESTS + " TEXT");
        } else {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOM_BOOKINGS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOMS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICES);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_BOOKINGS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_OFFERS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ATTRACTIONS);
            onCreate(db);
        }
    }

    // NEW: Get all offers
    public List<Offer> getAllOffers() {
        List<Offer> offers = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_OFFER_ID, COLUMN_OFFER_TITLE, COLUMN_OFFER_DESCRIPTION,
                COLUMN_OFFER_DISCOUNT, COLUMN_OFFER_VALID_UNTIL, COLUMN_OFFER_IMAGE, COLUMN_OFFER_CODE};

        Cursor cursor = db.query(TABLE_OFFERS, columns, null, null, null, null, COLUMN_OFFER_VALID_UNTIL + " ASC");

        while (cursor.moveToNext()) {
            Offer offer = new Offer();
            offer.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_OFFER_ID)));
            offer.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OFFER_TITLE)));
            offer.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OFFER_DESCRIPTION)));
            offer.setDiscount(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_OFFER_DISCOUNT)));
            offer.setValidUntil(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OFFER_VALID_UNTIL)));
            offer.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_OFFER_IMAGE)));
            offer.setOfferCode(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OFFER_CODE)));
            offers.add(offer);
        }
        cursor.close();
        return offers;
    }

    // NEW: Get all attractions
    public List<Attraction> getAllAttractions() {
        List<Attraction> attractions = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ATTRACTION_ID, COLUMN_ATTRACTION_NAME, COLUMN_ATTRACTION_DESCRIPTION,
                COLUMN_ATTRACTION_DISTANCE, COLUMN_ATTRACTION_PRICE, COLUMN_ATTRACTION_IMAGE,
                COLUMN_ATTRACTION_TYPE, COLUMN_ATTRACTION_LOCATION};

        Cursor cursor = db.query(TABLE_ATTRACTIONS, columns, null, null, null, null, COLUMN_ATTRACTION_DISTANCE + " ASC");

        while (cursor.moveToNext()) {
            Attraction attraction = new Attraction();
            attraction.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_ID)));
            attraction.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_NAME)));
            attraction.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_DESCRIPTION)));
            attraction.setDistance(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_DISTANCE)));
            attraction.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_PRICE)));
            attraction.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_IMAGE)));
            attraction.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_TYPE)));
            attraction.setLocation(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ATTRACTION_LOCATION)));
            attractions.add(attraction);
        }
        cursor.close();
        return attractions;
    }

    // All existing methods remain the same below this point...
    // SERVICE METHODS
    public List<Service> getAllServices() {
        List<Service> services = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_SERVICE_ID, COLUMN_SERVICE_NAME, COLUMN_SERVICE_TYPE,
                COLUMN_SERVICE_DESCRIPTION, COLUMN_SERVICE_PRICE,
                COLUMN_SERVICE_DURATION, COLUMN_SERVICE_IMAGE};

        Cursor cursor = db.query(TABLE_SERVICES, columns, null, null, null, null, COLUMN_SERVICE_TYPE + " ASC");

        while (cursor.moveToNext()) {
            Service service = new Service();
            service.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_ID)));
            service.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));
            service.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_TYPE)));
            service.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DESCRIPTION)));
            service.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_PRICE)));
            service.setDuration(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DURATION)));
            service.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_IMAGE)));
            services.add(service);
        }
        cursor.close();
        return services;
    }

    public List<Service> getServicesByType(String type) {
        List<Service> services = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_SERVICE_ID, COLUMN_SERVICE_NAME, COLUMN_SERVICE_TYPE,
                COLUMN_SERVICE_DESCRIPTION, COLUMN_SERVICE_PRICE,
                COLUMN_SERVICE_DURATION, COLUMN_SERVICE_IMAGE};
        String selection = COLUMN_SERVICE_TYPE + " = ?";
        String[] selectionArgs = {type};

        Cursor cursor = db.query(TABLE_SERVICES, columns, selection, selectionArgs, null, null, COLUMN_SERVICE_NAME + " ASC");

        while (cursor.moveToNext()) {
            Service service = new Service();
            service.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_ID)));
            service.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));
            service.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_TYPE)));
            service.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DESCRIPTION)));
            service.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_PRICE)));
            service.setDuration(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DURATION)));
            service.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_IMAGE)));
            services.add(service);
        }
        cursor.close();
        return services;
    }

    public Service getServiceById(int serviceId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_SERVICE_ID, COLUMN_SERVICE_NAME, COLUMN_SERVICE_TYPE,
                COLUMN_SERVICE_DESCRIPTION, COLUMN_SERVICE_PRICE,
                COLUMN_SERVICE_DURATION, COLUMN_SERVICE_IMAGE};
        String selection = COLUMN_SERVICE_ID + " = ?";
        String[] selectionArgs = {String.valueOf(serviceId)};

        Cursor cursor = db.query(TABLE_SERVICES, columns, selection, selectionArgs, null, null, null);

        Service service = null;
        if (cursor.moveToFirst()) {
            service = new Service();
            service.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_ID)));
            service.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));
            service.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_TYPE)));
            service.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DESCRIPTION)));
            service.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_PRICE)));
            service.setDuration(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_DURATION)));
            service.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_IMAGE)));
        }
        cursor.close();
        return service;
    }

    public boolean addServiceBooking(String email, String serviceName, String date, String time, int guests, double totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_SERVICE_NAME, serviceName);
        values.put(COLUMN_SERVICE_BOOKING_DATE, date);
        values.put(COLUMN_SERVICE_BOOKING_TIME, time);
        values.put(COLUMN_SERVICE_GUEST_COUNT, guests);
        values.put(COLUMN_TOTAL_PRICE, totalPrice);

        long result = db.insert(TABLE_SERVICE_BOOKINGS, null, values);
        return result != -1;
    }

    public boolean registerUser(String email, String password, String fullname, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_FULLNAME, fullname);
        values.put(COLUMN_PHONE, phone);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_EMAIL + " = ?" + " AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }

    public String getUserFullName(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_FULLNAME};
        String selection = COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        String fullName = "";
        if (cursor.moveToFirst()) {
            fullName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FULLNAME));
        }
        cursor.close();
        return fullName;
    }

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ROOM_ID, COLUMN_ROOM_NAME, COLUMN_ROOM_TYPE, COLUMN_ROOM_DESCRIPTION,
                COLUMN_ROOM_PRICE, COLUMN_ROOM_CAPACITY, COLUMN_ROOM_IMAGE, COLUMN_ROOM_FEATURES};

        Cursor cursor = db.query(TABLE_ROOMS, columns, null, null, null, null, COLUMN_ROOM_PRICE + " ASC");

        while (cursor.moveToNext()) {
            Room room = new Room();
            room.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID)));
            room.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME)));
            room.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_TYPE)));
            room.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_DESCRIPTION)));
            room.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ROOM_PRICE)));
            room.setCapacity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_CAPACITY)));
            room.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_IMAGE)));
            room.setFeatures(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_FEATURES)));
            rooms.add(room);
        }
        cursor.close();
        return rooms;
    }

    public List<Room> getRoomsByType(String type) {
        List<Room> rooms = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ROOM_ID, COLUMN_ROOM_NAME, COLUMN_ROOM_TYPE, COLUMN_ROOM_DESCRIPTION,
                COLUMN_ROOM_PRICE, COLUMN_ROOM_CAPACITY, COLUMN_ROOM_IMAGE, COLUMN_ROOM_FEATURES};
        String selection = COLUMN_ROOM_TYPE + " = ?";
        String[] selectionArgs = {type};

        Cursor cursor = db.query(TABLE_ROOMS, columns, selection, selectionArgs, null, null, COLUMN_ROOM_PRICE + " ASC");

        while (cursor.moveToNext()) {
            Room room = new Room();
            room.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID)));
            room.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME)));
            room.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_TYPE)));
            room.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_DESCRIPTION)));
            room.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ROOM_PRICE)));
            room.setCapacity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_CAPACITY)));
            room.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_IMAGE)));
            room.setFeatures(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_FEATURES)));
            rooms.add(room);
        }
        cursor.close();
        return rooms;
    }

    public Room getRoomById(int roomId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ROOM_ID, COLUMN_ROOM_NAME, COLUMN_ROOM_TYPE, COLUMN_ROOM_DESCRIPTION,
                COLUMN_ROOM_PRICE, COLUMN_ROOM_CAPACITY, COLUMN_ROOM_IMAGE, COLUMN_ROOM_FEATURES};
        String selection = COLUMN_ROOM_ID + " = ?";
        String[] selectionArgs = {String.valueOf(roomId)};

        Cursor cursor = db.query(TABLE_ROOMS, columns, selection, selectionArgs, null, null, null);

        Room room = null;
        if (cursor.moveToFirst()) {
            room = new Room();
            room.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID)));
            room.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME)));
            room.setType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_TYPE)));
            room.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_DESCRIPTION)));
            room.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ROOM_PRICE)));
            room.setCapacity(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_CAPACITY)));
            room.setImageResource(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_IMAGE)));
            room.setFeatures(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_FEATURES)));
        }
        cursor.close();
        return room;
    }

    public boolean addRoomBooking(String email, String roomType, String checkIn, String checkOut, int guests, double totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_ROOM_TYPE, roomType);
        values.put(COLUMN_CHECK_IN, checkIn);
        values.put(COLUMN_CHECK_OUT, checkOut);
        values.put(COLUMN_GUESTS, guests);
        values.put(COLUMN_TOTAL_PRICE, totalPrice);

        long result = db.insert(TABLE_ROOM_BOOKINGS, null, values);
        return result != -1;
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count > 0;
    }


    // NEW METHODS FOR BOOKINGS MANAGEMENT
    public List<RoomBooking> getUserRoomBookings(String email) {
        List<RoomBooking> bookings = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_BOOKING_ID, COLUMN_ROOM_TYPE, COLUMN_CHECK_IN,
                COLUMN_CHECK_OUT, COLUMN_GUESTS, COLUMN_TOTAL_PRICE, COLUMN_STATUS};
        String selection = COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_ROOM_BOOKINGS, columns, selection, selectionArgs,
                null, null, COLUMN_CHECK_IN + " DESC");

        while (cursor.moveToNext()) {
            RoomBooking booking = new RoomBooking();
            booking.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BOOKING_ID)));
            booking.setRoomType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_TYPE)));
            booking.setCheckIn(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CHECK_IN)));
            booking.setCheckOut(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CHECK_OUT)));
            booking.setGuests(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GUESTS)));
            booking.setTotalPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_PRICE)));
            booking.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS)));
            bookings.add(booking);
        }
        cursor.close();
        return bookings;
    }


    public List<ServiceBooking> getUserServiceBookings(String email) {
        List<ServiceBooking> bookings = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_SERVICE_BOOKING_ID, COLUMN_SERVICE_NAME,
                COLUMN_SERVICE_BOOKING_DATE, COLUMN_SERVICE_BOOKING_TIME,
                COLUMN_SERVICE_GUEST_COUNT, COLUMN_TOTAL_PRICE, COLUMN_STATUS};
        String selection = COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_SERVICE_BOOKINGS, columns, selection, selectionArgs,
                null, null, COLUMN_SERVICE_BOOKING_DATE + " DESC");

        while (cursor.moveToNext()) {
            ServiceBooking booking = new ServiceBooking();
            booking.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_BOOKING_ID)));
            booking.setServiceName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_NAME)));
            booking.setBookingDate(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_BOOKING_DATE)));
            booking.setBookingTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_BOOKING_TIME)));
            booking.setGuestCount(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SERVICE_GUEST_COUNT)));
            booking.setTotalPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL_PRICE)));
            booking.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS)));
            bookings.add(booking);
        }
        cursor.close();
        return bookings;
    }

    public boolean cancelRoomBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_STATUS, "Cancelled");

        String whereClause = COLUMN_BOOKING_ID + " = ?";
        String[] whereArgs = {String.valueOf(bookingId)};

        int result = db.update(TABLE_ROOM_BOOKINGS, values, whereClause, whereArgs);
        return result > 0;
    }

    public boolean cancelServiceBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_STATUS, "Cancelled");

        String whereClause = COLUMN_SERVICE_BOOKING_ID + " = ?";
        String[] whereArgs = {String.valueOf(bookingId)};

        int result = db.update(TABLE_SERVICE_BOOKINGS, values, whereClause, whereArgs);
        return result > 0;
    }

    public int getRoomBookingCount(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_BOOKING_ID};
        String selection = COLUMN_EMAIL + " = ? AND " + COLUMN_STATUS + " = 'Confirmed'";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_ROOM_BOOKINGS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count;
    }

    public int getServiceBookingCount(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_SERVICE_BOOKING_ID};
        String selection = COLUMN_EMAIL + " = ? AND " + COLUMN_STATUS + " = 'Confirmed'";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_SERVICE_BOOKINGS, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        return count;
    }


    // NEW: Get user details with preferences
    public User getUserDetails(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {
                COLUMN_ID, COLUMN_EMAIL, COLUMN_FULLNAME, COLUMN_PHONE,
                COLUMN_PREFERRED_ROOM_TYPE, COLUMN_PREFERRED_SERVICE_TYPE,
                COLUMN_TRAVEL_DATES, COLUMN_SPECIAL_REQUESTS
        };
        String selection = COLUMN_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);

        User user = null;
        if (cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)));
            user.setFullName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FULLNAME)));
            user.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)));
            user.setPreferredRoomType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PREFERRED_ROOM_TYPE)));
            user.setPreferredServiceType(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PREFERRED_SERVICE_TYPE)));
            user.setTravelDates(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TRAVEL_DATES)));
            user.setSpecialRequests(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SPECIAL_REQUESTS)));
        }
        cursor.close();
        return user;
    }

    // NEW: Update user profile
    public boolean updateUserProfile(String email, String fullName, String phone,
                                     String preferredRoomType, String preferredServiceType,
                                     String travelDates, String specialRequests) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FULLNAME, fullName);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_PREFERRED_ROOM_TYPE, preferredRoomType);
        values.put(COLUMN_PREFERRED_SERVICE_TYPE, preferredServiceType);
        values.put(COLUMN_TRAVEL_DATES, travelDates);
        values.put(COLUMN_SPECIAL_REQUESTS, specialRequests);

        String whereClause = COLUMN_EMAIL + " = ?";
        String[] whereArgs = {email};

        int result = db.update(TABLE_USERS, values, whereClause, whereArgs);
        return result > 0;
    }

    // NEW: Get all bookings for a user (both room and service)
    public List<BookingHistory> getUserBookingHistory(String email) {
        List<BookingHistory> bookingHistory = new ArrayList<>();

        // Get room bookings
        List<RoomBooking> roomBookings = getUserRoomBookings(email);
        for (RoomBooking roomBooking : roomBookings) {
            BookingHistory history = new BookingHistory();
            history.setType("Room");
            history.setItemName(roomBooking.getRoomType());
            history.setDate(roomBooking.getCheckIn() + " to " + roomBooking.getCheckOut());
            history.setPrice(roomBooking.getTotalPrice());
            history.setStatus(roomBooking.getStatus());
            bookingHistory.add(history);
        }

        // Get service bookings
        List<ServiceBooking> serviceBookings = getUserServiceBookings(email);
        for (ServiceBooking serviceBooking : serviceBookings) {
            BookingHistory history = new BookingHistory();
            history.setType("Service");
            history.setItemName(serviceBooking.getServiceName());
            history.setDate(serviceBooking.getBookingDate() + " " + serviceBooking.getBookingTime());
            history.setPrice(serviceBooking.getTotalPrice());
            history.setStatus(serviceBooking.getStatus());
            bookingHistory.add(history);
        }

        return bookingHistory;
    }

    // NEW: Get user statistics
    public UserStats getUserStats(String email) {
        UserStats stats = new UserStats();
        stats.setTotalRoomBookings(getRoomBookingCount(email));
        stats.setTotalServiceBookings(getServiceBookingCount(email));
        stats.setTotalSpent(calculateTotalSpent(email));
        return stats;
    }

    private double calculateTotalSpent(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        // Calculate total from room bookings
        double roomTotal = 0;
        String roomQuery = "SELECT SUM(" + COLUMN_TOTAL_PRICE + ") FROM " + TABLE_ROOM_BOOKINGS +
                " WHERE " + COLUMN_EMAIL + " = ? AND " + COLUMN_STATUS + " = 'Confirmed'";
        Cursor roomCursor = db.rawQuery(roomQuery, new String[]{email});
        if (roomCursor.moveToFirst()) {
            roomTotal = roomCursor.getDouble(0);
        }
        roomCursor.close();

        // Calculate total from service bookings
        double serviceTotal = 0;
        String serviceQuery = "SELECT SUM(" + COLUMN_TOTAL_PRICE + ") FROM " + TABLE_SERVICE_BOOKINGS +
                " WHERE " + COLUMN_EMAIL + " = ? AND " + COLUMN_STATUS + " = 'Confirmed'";
        Cursor serviceCursor = db.rawQuery(serviceQuery, new String[]{email});
        if (serviceCursor.moveToFirst()) {
            serviceTotal = serviceCursor.getDouble(0);
        }
        serviceCursor.close();

        return roomTotal + serviceTotal;
    }
}
// NEW: User model class with preferences
class User {
    private int id;
    private String email;
    private String fullName;
    private String phone;
    private String preferredRoomType;
    private String preferredServiceType;
    private String travelDates;
    private String specialRequests;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPreferredRoomType() { return preferredRoomType; }
    public void setPreferredRoomType(String preferredRoomType) { this.preferredRoomType = preferredRoomType; }
    public String getPreferredServiceType() { return preferredServiceType; }
    public void setPreferredServiceType(String preferredServiceType) { this.preferredServiceType = preferredServiceType; }
    public String getTravelDates() { return travelDates; }
    public void setTravelDates(String travelDates) { this.travelDates = travelDates; }
    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }
}

// NEW: Booking History model
class BookingHistory {
    private String type;
    private String itemName;
    private String date;
    private double price;
    private String status;

    // Getters and setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

// NEW: User Statistics model
class UserStats {
    private int totalRoomBookings;
    private int totalServiceBookings;
    private double totalSpent;

    // Getters and setters
    public int getTotalRoomBookings() { return totalRoomBookings; }
    public void setTotalRoomBookings(int totalRoomBookings) { this.totalRoomBookings = totalRoomBookings; }
    public int getTotalServiceBookings() { return totalServiceBookings; }
    public void setTotalServiceBookings(int totalServiceBookings) { this.totalServiceBookings = totalServiceBookings; }
    public double getTotalSpent() { return totalSpent; }
    public void setTotalSpent(double totalSpent) { this.totalSpent = totalSpent; }
}
// Model classes
class RoomBooking {
    private int id;
    private String roomType;
    private String checkIn;
    private String checkOut;
    private int guests;
    private double totalPrice;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public String getCheckIn() { return checkIn; }
    public void setCheckIn(String checkIn) { this.checkIn = checkIn; }
    public String getCheckOut() { return checkOut; }
    public void setCheckOut(String checkOut) { this.checkOut = checkOut; }
    public int getGuests() { return guests; }
    public void setGuests(int guests) { this.guests = guests; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

class ServiceBooking {
    private int id;
    private String serviceName;
    private String bookingDate;
    private String bookingTime;
    private int guestCount;
    private double totalPrice;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
    public String getBookingTime() { return bookingTime; }
    public void setBookingTime(String bookingTime) { this.bookingTime = bookingTime; }
    public int getGuestCount() { return guestCount; }
    public void setGuestCount(int guestCount) { this.guestCount = guestCount; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

class Service {
    private int id;
    private String name;
    private String type;
    private String description;
    private double price;
    private String duration;
    private int imageResource;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }
}

class Room {
    private int id;
    private String name;
    private String type;
    private String description;
    private double price;
    private int capacity;
    private int imageResource;
    private String features;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }
    public String getFeatures() { return features; }
    public void setFeatures(String features) { this.features = features; }
}

// NEW: Offer model class
class Offer {
    private int id;
    private String title;
    private String description;
    private double discount;
    private String validUntil;
    private int imageResource;
    private String offerCode;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }
    public String getValidUntil() { return validUntil; }
    public void setValidUntil(String validUntil) { this.validUntil = validUntil; }
    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }
    public String getOfferCode() { return offerCode; }
    public void setOfferCode(String offerCode) { this.offerCode = offerCode; }
}

// NEW: Attraction model class
class Attraction {
    private int id;
    private String name;
    private String description;
    private double distance;
    private double price;
    private int imageResource;
    private String type;
    private String location;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}