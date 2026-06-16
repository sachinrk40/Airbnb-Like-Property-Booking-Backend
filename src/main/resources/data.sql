-- USERS

INSERT INTO users (id, name, email, role)
VALUES (1, 'Sachin Kudari', 'sachin.host@gmail.com', 'HOST'),

       (2, 'Priya Sharma', 'priya.host@gmail.com', 'HOST'),

       (3, 'Amit Verma', 'amit.guest@gmail.com', 'GUEST'),

       (4, 'Sneha Reddy', 'sneha.guest@gmail.com', 'GUEST'),

       (5, 'Arjun Patel', 'arjun.guest@gmail.com', 'GUEST');


-- PROPERTIES

INSERT INTO properties
(id,
 title,
 description,
 location,
 price_per_night,
 host_id)
VALUES (1,
        'Luxury Apartment Bangalore',
        'Luxury apartment near HITEC City',
        'Bangalore',
        4500,
        1),

       (2,
        'Beach Villa Goa',
        'Private beach villa with swimming pool',
        'Goa',
        8500,
        1),

       (3,
        'Mountain View Cottage',
        'Beautiful hill station cottage',
        'Ooty',
        3500,
        2),

       (4,
        'Business Apartment Hyderabad',
        'Perfect stay for business travellers',
        'Hyderabad',
        5000,
        2);


-- AVAILABILITY

INSERT INTO property_availability
(id,
 property_id,
 available_from,
 available_to)
VALUES (1,
        1,
        '2026-06-01',
        '2026-12-31'),

       (2,
        2,
        '2026-06-01',
        '2026-12-31'),

       (3,
        3,
        '2026-06-01',
        '2026-12-31'),

       (4,
        4,
        '2026-06-01',
        '2026-12-31');


-- BOOKINGS

INSERT INTO bookings
(id,
 property_id,
 guest_id,
 start_date,
 end_date,
 total_price,
 status)
VALUES (1,
        1,
        2,
        '2026-07-10',
        '2026-07-12',
        9000,
        'COMPLETED'),

       (2,
        2,
        4,
        '2026-07-15',
        '2026-07-18',
        25500,
        'CONFIRMED'),

       (3,
        3,
        5,
        '2026-08-01',
        '2026-08-03',
        7000,
        'REQUESTED');


-- REVIEWS

INSERT INTO reviews
(id,
 property_id,
 guest_id,
 rating,
 comment)
VALUES (1,
        1,
        2,
        5,
        'Excellent stay and hospitality'),

       (2,
        1,
        4,
        4,
        'Very clean and comfortable stay'),

       (3,
        3,
        5,
        4,
        'Beautiful mountain view and peaceful stay');