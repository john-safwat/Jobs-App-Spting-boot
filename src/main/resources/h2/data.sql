INSERT INTO COMPANIES (
    ID,
    NAME,
    SLUG,
    LEGAL_NAME,
    DESCRIPTION,
    INDUSTRY_ID,
    COMPANY_SIZE,
    COMPANY_TYPE,
    FOUNDED_YEAR,
    WEBSITE_URL,
    LOGO_URL,
    COVER_IMAGE_URL,
    HEADQUARTERS_COUNTRY,
    HEADQUARTERS_CITY,
    HEADQUARTERS_ADDRESS,
    PHONE,
    EMAIL,
    LINKEDIN_URL,
    FACEBOOK_URL,
    TWITTER_URL,
    INSTAGRAM_URL,
    IS_VERIFIED,
    VERIFICATION_STATUS,
    STATUS,
    CREATED_BY_USER_ID,
    CREATED_AT,
    UPDATED_AT,
    DELETED_AT
)
SELECT
    ('00000000-0000-0000-0000-' || LPAD(X::TEXT, 12, '0'))::UUID,
    'Company ' || LPAD(X::TEXT, 3, '0'),
    'company-' || LPAD(X::TEXT, 3, '0'),
    'Company ' || LPAD(X::TEXT, 3, '0') || ' LLC',
    lo_from_bytea(
        0,
        convert_to(
            'Company ' || LPAD(X::TEXT, 3, '0') || ' is sample data for local development and API testing.',
            'UTF8'
        )
    ),
    100 + MOD(X, 10),
    CASE MOD(X, 6)
        WHEN 0 THEN '1-10'
        WHEN 1 THEN '11-50'
        WHEN 2 THEN '51-200'
        WHEN 3 THEN '201-500'
        WHEN 4 THEN '501-1000'
        ELSE '1001-5000'
    END,
    CASE MOD(X, 5)
        WHEN 0 THEN 'PRIVATE'
        WHEN 1 THEN 'PUBLIC'
        WHEN 2 THEN 'STARTUP'
        WHEN 3 THEN 'NON_PROFIT'
        ELSE 'GOVERNMENT'
    END,
    1990 + MOD(X, 35),
    'https://company-' || LPAD(X::TEXT, 3, '0') || '.example.com',
    'https://cdn.example.com/logos/company-' || LPAD(X::TEXT, 3, '0') || '.png',
    'https://cdn.example.com/covers/company-' || LPAD(X::TEXT, 3, '0') || '.jpg',
    CASE MOD(X, 10)
        WHEN 0 THEN 'Egypt'
        WHEN 1 THEN 'United States'
        WHEN 2 THEN 'United Kingdom'
        WHEN 3 THEN 'Germany'
        WHEN 4 THEN 'United Arab Emirates'
        WHEN 5 THEN 'Canada'
        WHEN 6 THEN 'France'
        WHEN 7 THEN 'Saudi Arabia'
        WHEN 8 THEN 'Netherlands'
        ELSE 'Singapore'
    END,
    CASE MOD(X, 10)
        WHEN 0 THEN 'Cairo'
        WHEN 1 THEN 'Austin'
        WHEN 2 THEN 'London'
        WHEN 3 THEN 'Berlin'
        WHEN 4 THEN 'Dubai'
        WHEN 5 THEN 'Toronto'
        WHEN 6 THEN 'Paris'
        WHEN 7 THEN 'Riyadh'
        WHEN 8 THEN 'Amsterdam'
        ELSE 'Singapore'
    END,
    (100 + X) || ' Market Street',
    '+20-100-' || LPAD((1000000 + X)::TEXT, 7, '0'),
    'contact@company-' || LPAD(X::TEXT, 3, '0') || '.example.com',
    'https://www.linkedin.com/company/company-' || LPAD(X::TEXT, 3, '0'),
    'https://www.facebook.com/company-' || LPAD(X::TEXT, 3, '0'),
    'https://twitter.com/company' || LPAD(X::TEXT, 3, '0'),
    'https://www.instagram.com/company' || LPAD(X::TEXT, 3, '0'),
    MOD(X, 3) = 0,
    CASE
        WHEN MOD(X, 3) = 0 THEN 'VERIFIED'
        WHEN MOD(X, 3) = 1 THEN 'PENDING'
        ELSE 'REJECTED'
    END,
    CASE
        WHEN MOD(X, 15) = 0 THEN 'SUSPENDED'
        WHEN MOD(X, 7) = 0 THEN 'INACTIVE'
        ELSE 'ACTIVE'
    END,
    1000 + X,
    TIMESTAMP WITH TIME ZONE '2026-05-01 09:00:00+00:00' + (MOD(X - 1, 28) * INTERVAL '1 day'),
    TIMESTAMP WITH TIME ZONE '2026-05-01 10:00:00+00:00' + (MOD(X - 1, 28) * INTERVAL '1 day'),
    CASE
        WHEN MOD(X, 30) = 0 THEN TIMESTAMP WITH TIME ZONE '2026-05-01 11:00:00+00:00' + (MOD(X - 1, 28) * INTERVAL '1 day')
        ELSE NULL
    END
FROM generate_series(1, 100) AS s(X)
ON CONFLICT (SLUG) DO NOTHING;
