--
-- PostgreSQL database dump
--

-- Dumped from database version 10.23 (Ubuntu 10.23-0ubuntu0.18.04.2)
-- Dumped by pg_dump version 14.11 (Ubuntu 14.11-0ubuntu0.22.04.1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'LATIN1';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Name: somtoday; Type: SCHEMA; Schema: -; Owner: dab_di23242b_222
--

CREATE SCHEMA somtoday;


ALTER SCHEMA somtoday OWNER TO dab_di23242b_222;

--
-- Name: update_added_to_calendar(); Type: FUNCTION; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE FUNCTION somtoday.update_added_to_calendar() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
BEGIN
    NEW.added_to_calendar := TRUE;
    RETURN NEW;
END;
$$;


ALTER FUNCTION somtoday.update_added_to_calendar() OWNER TO dab_di23242b_222;

--
-- Name: update_status_to_overdue(); Type: FUNCTION; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE FUNCTION somtoday.update_status_to_overdue() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
BEGIN
    UPDATE somtoday.students_and_homework sh
    SET status = 'overdue'
    FROM somtoday.homework h
    WHERE h.due_date < CURRENT_DATE AND h.id = NEW.homework_id AND sh.homework_id = NEW.homework_id;
    RETURN NEW;
END;
$$;


ALTER FUNCTION somtoday.update_status_to_overdue() OWNER TO dab_di23242b_222;

SET default_tablespace = '';

--
-- Name: account; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.account (
    id integer NOT NULL,
    user_id integer
);


ALTER TABLE somtoday.account OWNER TO dab_di23242b_222;

--
-- Name: Account_id_seq; Type: SEQUENCE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE SEQUENCE somtoday."Account_id_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE somtoday."Account_id_seq" OWNER TO dab_di23242b_222;

--
-- Name: Account_id_seq; Type: SEQUENCE OWNED BY; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER SEQUENCE somtoday."Account_id_seq" OWNED BY somtoday.account.id;


--
-- Name: homework; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.homework (
    id integer NOT NULL,
    description character varying(255),
    time_indication integer,
    is_cuttable boolean,
    due_date date,
    class_id integer
);


ALTER TABLE somtoday.homework OWNER TO dab_di23242b_222;

--
-- Name: Homework_id_seq; Type: SEQUENCE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE SEQUENCE somtoday."Homework_id_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE somtoday."Homework_id_seq" OWNER TO dab_di23242b_222;

--
-- Name: Homework_id_seq; Type: SEQUENCE OWNED BY; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER SEQUENCE somtoday."Homework_id_seq" OWNED BY somtoday.homework.id;


--
-- Name: person; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.person (
    id integer NOT NULL,
    first_name character varying(255),
    last_name character varying(255),
    email character varying(255),
    password character varying(255)
);


ALTER TABLE somtoday.person OWNER TO dab_di23242b_222;

--
-- Name: Person_id_seq; Type: SEQUENCE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE SEQUENCE somtoday."Person_id_seq"
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE somtoday."Person_id_seq" OWNER TO dab_di23242b_222;

--
-- Name: Person_id_seq; Type: SEQUENCE OWNED BY; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER SEQUENCE somtoday."Person_id_seq" OWNED BY somtoday.person.id;


--
-- Name: admin; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.admin (
    admin_id integer NOT NULL
);


ALTER TABLE somtoday.admin OWNER TO dab_di23242b_222;

--
-- Name: class; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.class (
    class_id integer NOT NULL,
    name character varying(255) NOT NULL,
    teacher_id integer NOT NULL
);


ALTER TABLE somtoday.class OWNER TO dab_di23242b_222;

--
-- Name: class_id_seq; Type: SEQUENCE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE SEQUENCE somtoday.class_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE somtoday.class_id_seq OWNER TO dab_di23242b_222;

--
-- Name: class_id_seq; Type: SEQUENCE OWNED BY; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER SEQUENCE somtoday.class_id_seq OWNED BY somtoday.class.class_id;


--
-- Name: classes_and_students; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.classes_and_students (
    class_id integer NOT NULL,
    student_id integer NOT NULL
);


ALTER TABLE somtoday.classes_and_students OWNER TO dab_di23242b_222;

--
-- Name: lesson; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.lesson (
    id integer NOT NULL,
    class_id integer NOT NULL,
    date date,
    start_time time without time zone,
    duration integer DEFAULT 1
);


ALTER TABLE somtoday.lesson OWNER TO dab_di23242b_222;

--
-- Name: lesson_id_seq; Type: SEQUENCE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE SEQUENCE somtoday.lesson_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE somtoday.lesson_id_seq OWNER TO dab_di23242b_222;

--
-- Name: lesson_id_seq; Type: SEQUENCE OWNED BY; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER SEQUENCE somtoday.lesson_id_seq OWNED BY somtoday.lesson.id;


--
-- Name: student; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.student (
    student_id integer NOT NULL
);


ALTER TABLE somtoday.student OWNER TO dab_di23242b_222;

--
-- Name: students_and_homework; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.students_and_homework (
    student_id integer,
    homework_id integer,
    student_homework_id integer NOT NULL,
    "time" time without time zone,
    date date,
    added_to_calendar boolean DEFAULT false,
    duration integer,
    status character varying(255) DEFAULT 'pending'::character varying
);


ALTER TABLE somtoday.students_and_homework OWNER TO dab_di23242b_222;

--
-- Name: students_and_homework_student_homework_id_seq; Type: SEQUENCE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE SEQUENCE somtoday.students_and_homework_student_homework_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE somtoday.students_and_homework_student_homework_id_seq OWNER TO dab_di23242b_222;

--
-- Name: students_and_homework_student_homework_id_seq; Type: SEQUENCE OWNED BY; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER SEQUENCE somtoday.students_and_homework_student_homework_id_seq OWNED BY somtoday.students_and_homework.student_homework_id;


--
-- Name: teacher; Type: TABLE; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TABLE somtoday.teacher (
    teacher_id integer NOT NULL
);


ALTER TABLE somtoday.teacher OWNER TO dab_di23242b_222;

--
-- Name: account id; Type: DEFAULT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.account ALTER COLUMN id SET DEFAULT nextval('somtoday."Account_id_seq"'::regclass);


--
-- Name: class class_id; Type: DEFAULT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.class ALTER COLUMN class_id SET DEFAULT nextval('somtoday.class_id_seq'::regclass);


--
-- Name: homework id; Type: DEFAULT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.homework ALTER COLUMN id SET DEFAULT nextval('somtoday."Homework_id_seq"'::regclass);


--
-- Name: lesson id; Type: DEFAULT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.lesson ALTER COLUMN id SET DEFAULT nextval('somtoday.lesson_id_seq'::regclass);


--
-- Name: person id; Type: DEFAULT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.person ALTER COLUMN id SET DEFAULT nextval('somtoday."Person_id_seq"'::regclass);


--
-- Name: students_and_homework student_homework_id; Type: DEFAULT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.students_and_homework ALTER COLUMN student_homework_id SET DEFAULT nextval('somtoday.students_and_homework_student_homework_id_seq'::regclass);


--
-- Data for Name: account; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.account VALUES (1, 5);
INSERT INTO somtoday.account VALUES (2, 1);
INSERT INTO somtoday.account VALUES (3, 2);
INSERT INTO somtoday.account VALUES (4, 3);
INSERT INTO somtoday.account VALUES (5, 4);
INSERT INTO somtoday.account VALUES (6, 6);
INSERT INTO somtoday.account VALUES (7, 7);


--
-- Data for Name: admin; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.admin VALUES (14);


--
-- Data for Name: class; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.class VALUES (1, 'Security 1', 16);
INSERT INTO somtoday.class VALUES (27, 'test', 16);
INSERT INTO somtoday.class VALUES (29, 'TEST DONT DELETE', 16);
INSERT INTO somtoday.class VALUES (35, 'security20', 16);
INSERT INTO somtoday.class VALUES (36, 'Geneeskunde', 16);


--
-- Data for Name: classes_and_students; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.classes_and_students VALUES (27, 13);
INSERT INTO somtoday.classes_and_students VALUES (27, 17);
INSERT INTO somtoday.classes_and_students VALUES (1, 13);
INSERT INTO somtoday.classes_and_students VALUES (1, 28);
INSERT INTO somtoday.classes_and_students VALUES (36, 30);


--
-- Data for Name: homework; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.homework VALUES (1368115400, 'finish book', 4, false, '2024-06-27', 27);
INSERT INTO somtoday.homework VALUES (1040994882, 'be done with it', 4, false, '2024-06-29', 1);
INSERT INTO somtoday.homework VALUES (1422111761, 'ye', 2, false, '2024-06-14', 1);
INSERT INTO somtoday.homework VALUES (1695887841, 'Read chapter 2', 4, false, '2024-06-28', 36);


--
-- Data for Name: lesson; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.lesson VALUES (1, 1, '2024-06-25', '14:00:00', 1);
INSERT INTO somtoday.lesson VALUES (5, 36, '2024-06-30', '12:00:00', 4);


--
-- Data for Name: person; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.person VALUES (1, 'John', 'Smith', 'johnsmith@email.com', 'pwd1');
INSERT INTO somtoday.person VALUES (2, 'Alice ', 'Johnson', 'alice.johnson@example.com', '123');
INSERT INTO somtoday.person VALUES (3, 'Michael ', 'Smith', 'michael.smith@example.com', '123');
INSERT INTO somtoday.person VALUES (4, 'Jessica ', 'Brown', 'jessica.brown@example.com', '123');
INSERT INTO somtoday.person VALUES (5, 'David ', 'Wilson', 'david.wilson@example.com', '123');
INSERT INTO somtoday.person VALUES (6, 'Emily ', 'Davis', 'emily.davis@example.com', '123');
INSERT INTO somtoday.person VALUES (7, 'Christopher ', 'Martinez', 'christopher.martinez@example.com', '123');
INSERT INTO somtoday.person VALUES (8, 'Oliver ', 'Williams', 'oliver.williams@example.com', '123');
INSERT INTO somtoday.person VALUES (9, 'Charlotte ', 'Brown', 'charlotte.brown@example.com', '123');
INSERT INTO somtoday.person VALUES (10, 'Harry ', 'Taylor', 'harry.taylor@example.com
', '123');
INSERT INTO somtoday.person VALUES (11, 'Emily ', 'Wilson', 'emily.wilson@example.com', '123');
INSERT INTO somtoday.person VALUES (12, 'Aadi', 'Malhotra', 'aadimalhotra05@gmail.com', 'password');
INSERT INTO somtoday.person VALUES (13, 'Narek', 'Moradian', 'narekmoradian@gmail.com', '5e884898da28047151d0e56f8dc6292773603d0d6aabbdd62a11ef721d1542d8');
INSERT INTO somtoday.person VALUES (14, 'admin', 'admin', 'admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918');
INSERT INTO somtoday.person VALUES (15, 'Sami', 'Elmusharaf', 'sami@sami.com', '24964a2764be8975c0958a4fa05e4040f9f76adb6f50bb8e290349ecc31f7a5f');
INSERT INTO somtoday.person VALUES (16, 'Mohammed', 'Elhajj', 'elhajj@teacher.com', 'ca978112ca1bbdcafac231b39a23dc4da786eff8147c4e72b9807785afee48bb');
INSERT INTO somtoday.person VALUES (17, 'Abdullah', 'Mohammed', 'abdullah@gmail.com', '7d38852ae00d6bc23def586df1f3de8a22ec7d09cd5f32aea01cfe9c1140a2db');
INSERT INTO somtoday.person VALUES (27, 'test', 'user', 'test@gmail.com', '9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08');
INSERT INTO somtoday.person VALUES (28, 'Aadi', 'Moradian', 'Aadi@student.com', '8e7e8901db71e43682ac66e108a420bbe079ee06d5caa645edbecdc66782f70d');
INSERT INTO somtoday.person VALUES (29, 'Thijs', 'Koopman', 'Thijs@student.com', 'a6de259e2275cd2f558296adbc7fd7f444a051443d7ecb64d0927b90f4256784');
INSERT INTO somtoday.person VALUES (30, 'Serj', 'Moradian', 'serj@student.com', 'ca978112ca1bbdcafac231b39a23dc4da786eff8147c4e72b9807785afee48bb');


--
-- Data for Name: student; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.student VALUES (4);
INSERT INTO somtoday.student VALUES (5);
INSERT INTO somtoday.student VALUES (6);
INSERT INTO somtoday.student VALUES (7);
INSERT INTO somtoday.student VALUES (8);
INSERT INTO somtoday.student VALUES (9);
INSERT INTO somtoday.student VALUES (10);
INSERT INTO somtoday.student VALUES (11);
INSERT INTO somtoday.student VALUES (13);
INSERT INTO somtoday.student VALUES (15);
INSERT INTO somtoday.student VALUES (17);
INSERT INTO somtoday.student VALUES (27);
INSERT INTO somtoday.student VALUES (28);
INSERT INTO somtoday.student VALUES (29);
INSERT INTO somtoday.student VALUES (30);


--
-- Data for Name: students_and_homework; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.students_and_homework VALUES (17, 1368115400, 27, NULL, NULL, false, 4, 'overdue');
INSERT INTO somtoday.students_and_homework VALUES (4, 1368115400, 28, NULL, '2024-07-02', false, 10, 'overdue');
INSERT INTO somtoday.students_and_homework VALUES (13, 1368115400, 26, '16:40:00', '2024-06-29', true, 2, 'done');
INSERT INTO somtoday.students_and_homework VALUES (13, 1368115400, 29, NULL, NULL, false, 2, 'done');
INSERT INTO somtoday.students_and_homework VALUES (28, 1040994882, 31, NULL, NULL, false, 4, 'pending');
INSERT INTO somtoday.students_and_homework VALUES (13, 1040994882, 30, NULL, NULL, false, 2, 'done');
INSERT INTO somtoday.students_and_homework VALUES (13, 1040994882, 32, '16:52:00', '2024-06-13', true, 2, 'done');
INSERT INTO somtoday.students_and_homework VALUES (28, 1422111761, 34, NULL, NULL, false, 2, 'overdue');
INSERT INTO somtoday.students_and_homework VALUES (13, 1422111761, 33, NULL, NULL, false, 2, 'overdue');
INSERT INTO somtoday.students_and_homework VALUES (30, 1695887841, 35, '12:00:00', '2024-07-01', true, 2, 'overdue');
INSERT INTO somtoday.students_and_homework VALUES (30, 1695887841, 37, '12:00:00', '2024-07-05', true, 1, 'overdue');
INSERT INTO somtoday.students_and_homework VALUES (30, 1695887841, 36, '12:00:00', '2024-07-03', true, 1, 'overdue');


--
-- Data for Name: teacher; Type: TABLE DATA; Schema: somtoday; Owner: dab_di23242b_222
--

INSERT INTO somtoday.teacher VALUES (1);
INSERT INTO somtoday.teacher VALUES (2);
INSERT INTO somtoday.teacher VALUES (3);
INSERT INTO somtoday.teacher VALUES (16);


--
-- Name: Account_id_seq; Type: SEQUENCE SET; Schema: somtoday; Owner: dab_di23242b_222
--

SELECT pg_catalog.setval('somtoday."Account_id_seq"', 7, true);


--
-- Name: Homework_id_seq; Type: SEQUENCE SET; Schema: somtoday; Owner: dab_di23242b_222
--

SELECT pg_catalog.setval('somtoday."Homework_id_seq"', 9, true);


--
-- Name: Person_id_seq; Type: SEQUENCE SET; Schema: somtoday; Owner: dab_di23242b_222
--

SELECT pg_catalog.setval('somtoday."Person_id_seq"', 30, true);


--
-- Name: class_id_seq; Type: SEQUENCE SET; Schema: somtoday; Owner: dab_di23242b_222
--

SELECT pg_catalog.setval('somtoday.class_id_seq', 36, true);


--
-- Name: lesson_id_seq; Type: SEQUENCE SET; Schema: somtoday; Owner: dab_di23242b_222
--

SELECT pg_catalog.setval('somtoday.lesson_id_seq', 5, true);


--
-- Name: students_and_homework_student_homework_id_seq; Type: SEQUENCE SET; Schema: somtoday; Owner: dab_di23242b_222
--

SELECT pg_catalog.setval('somtoday.students_and_homework_student_homework_id_seq', 37, true);


--
-- Name: account Account_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.account
    ADD CONSTRAINT "Account_pkey" PRIMARY KEY (id);


--
-- Name: homework Homework_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.homework
    ADD CONSTRAINT "Homework_pkey" PRIMARY KEY (id);


--
-- Name: person Person_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.person
    ADD CONSTRAINT "Person_pkey" PRIMARY KEY (id);


--
-- Name: admin admin_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.admin
    ADD CONSTRAINT admin_pkey PRIMARY KEY (admin_id);


--
-- Name: class class_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.class
    ADD CONSTRAINT class_pkey PRIMARY KEY (class_id);


--
-- Name: classes_and_students classes_and_students_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.classes_and_students
    ADD CONSTRAINT classes_and_students_pkey PRIMARY KEY (class_id, student_id);


--
-- Name: lesson lesson_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.lesson
    ADD CONSTRAINT lesson_pkey PRIMARY KEY (id);


--
-- Name: student student_id_unique; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.student
    ADD CONSTRAINT student_id_unique UNIQUE (student_id);


--
-- Name: students_and_homework students_and_homework_pkey; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.students_and_homework
    ADD CONSTRAINT students_and_homework_pkey PRIMARY KEY (student_homework_id);


--
-- Name: teacher teacher_id_unique; Type: CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.teacher
    ADD CONSTRAINT teacher_id_unique UNIQUE (teacher_id);


--
-- Name: students_and_homework update_status_after_insert; Type: TRIGGER; Schema: somtoday; Owner: dab_di23242b_222
--

CREATE TRIGGER update_status_after_insert AFTER INSERT ON somtoday.students_and_homework FOR EACH ROW EXECUTE PROCEDURE somtoday.update_status_to_overdue();


--
-- Name: admin admin_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.admin
    ADD CONSTRAINT admin_id_fkey FOREIGN KEY (admin_id) REFERENCES somtoday.person(id);


--
-- Name: class class_teacher_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.class
    ADD CONSTRAINT class_teacher_id_fkey FOREIGN KEY (teacher_id) REFERENCES somtoday.teacher(teacher_id);


--
-- Name: classes_and_students classes_and_students_class_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.classes_and_students
    ADD CONSTRAINT classes_and_students_class_id_fkey FOREIGN KEY (class_id) REFERENCES somtoday.class(class_id) ON DELETE CASCADE;


--
-- Name: classes_and_students classes_and_students_student_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.classes_and_students
    ADD CONSTRAINT classes_and_students_student_id_fkey FOREIGN KEY (student_id) REFERENCES somtoday.student(student_id) ON DELETE CASCADE;


--
-- Name: homework fk_class_id; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.homework
    ADD CONSTRAINT fk_class_id FOREIGN KEY (class_id) REFERENCES somtoday.class(class_id);


--
-- Name: student fk_person_id; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.student
    ADD CONSTRAINT fk_person_id FOREIGN KEY (student_id) REFERENCES somtoday.person(id);


--
-- Name: teacher fk_teacher_id; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.teacher
    ADD CONSTRAINT fk_teacher_id FOREIGN KEY (teacher_id) REFERENCES somtoday.person(id);


--
-- Name: account fk_user_id; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.account
    ADD CONSTRAINT fk_user_id FOREIGN KEY (user_id) REFERENCES somtoday.person(id);


--
-- Name: lesson lesson_class_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.lesson
    ADD CONSTRAINT lesson_class_id_fkey FOREIGN KEY (class_id) REFERENCES somtoday.class(class_id);


--
-- Name: students_and_homework students_and_homework_homework_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.students_and_homework
    ADD CONSTRAINT students_and_homework_homework_id_fkey FOREIGN KEY (homework_id) REFERENCES somtoday.homework(id);


--
-- Name: students_and_homework students_and_homework_student_id_fkey; Type: FK CONSTRAINT; Schema: somtoday; Owner: dab_di23242b_222
--

ALTER TABLE ONLY somtoday.students_and_homework
    ADD CONSTRAINT students_and_homework_student_id_fkey FOREIGN KEY (student_id) REFERENCES somtoday.student(student_id);


--
-- PostgreSQL database dump complete
--

