--
-- PostgreSQL database dump
--

\restrict zr1eDhFswndie7A1CoK5GTzc2exBq6Jo4218n1VMehoQLPqkj9PdIPSvxXeeHua

-- Dumped from database version 17.10
-- Dumped by pg_dump version 17.10

-- Started on 2026-07-16 15:46:31

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 218 (class 1259 OID 16388)
-- Name: autos; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.autos (
    id integer NOT NULL,
    marca character varying(50) NOT NULL,
    modelo character varying(50) NOT NULL,
    anio integer NOT NULL,
    precio numeric(10,2) NOT NULL,
    id_tipo_vehiculo integer
);


ALTER TABLE public.autos OWNER TO postgres;

--
-- TOC entry 217 (class 1259 OID 16387)
-- Name: autos_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.autos_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.autos_id_seq OWNER TO postgres;

--
-- TOC entry 4838 (class 0 OID 0)
-- Dependencies: 217
-- Name: autos_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.autos_id_seq OWNED BY public.autos.id;


--
-- TOC entry 222 (class 1259 OID 16407)
-- Name: cliente; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.cliente (
    id integer NOT NULL,
    nombre character varying(50) NOT NULL,
    correo character varying(50) NOT NULL,
    telefono character varying(50) NOT NULL
);


ALTER TABLE public.cliente OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16406)
-- Name: cliente_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.cliente_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.cliente_id_seq OWNER TO postgres;

--
-- TOC entry 4839 (class 0 OID 0)
-- Dependencies: 221
-- Name: cliente_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.cliente_id_seq OWNED BY public.cliente.id;


--
-- TOC entry 223 (class 1259 OID 16413)
-- Name: favoritos_cliente; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.favoritos_cliente (
    id_cliente integer NOT NULL,
    id_auto integer NOT NULL,
    fecha_agregado timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.favoritos_cliente OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 16442)
-- Name: imagenes_auto; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.imagenes_auto (
    id integer NOT NULL,
    ruta_imagen character varying(255) NOT NULL,
    id_auto integer
);


ALTER TABLE public.imagenes_auto OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 16441)
-- Name: imagenes_auto_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.imagenes_auto_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.imagenes_auto_id_seq OWNER TO postgres;

--
-- TOC entry 4840 (class 0 OID 0)
-- Dependencies: 224
-- Name: imagenes_auto_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.imagenes_auto_id_seq OWNED BY public.imagenes_auto.id;


--
-- TOC entry 220 (class 1259 OID 16395)
-- Name: tipo_vehiculo; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.tipo_vehiculo (
    id integer NOT NULL,
    nombre character varying(50) NOT NULL
);


ALTER TABLE public.tipo_vehiculo OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 16394)
-- Name: tipo_vehiculo_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.tipo_vehiculo_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.tipo_vehiculo_id_seq OWNER TO postgres;

--
-- TOC entry 4841 (class 0 OID 0)
-- Dependencies: 219
-- Name: tipo_vehiculo_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.tipo_vehiculo_id_seq OWNED BY public.tipo_vehiculo.id;


--
-- TOC entry 4660 (class 2604 OID 16391)
-- Name: autos id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.autos ALTER COLUMN id SET DEFAULT nextval('public.autos_id_seq'::regclass);


--
-- TOC entry 4662 (class 2604 OID 16410)
-- Name: cliente id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cliente ALTER COLUMN id SET DEFAULT nextval('public.cliente_id_seq'::regclass);


--
-- TOC entry 4664 (class 2604 OID 16445)
-- Name: imagenes_auto id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.imagenes_auto ALTER COLUMN id SET DEFAULT nextval('public.imagenes_auto_id_seq'::regclass);


--
-- TOC entry 4661 (class 2604 OID 16398)
-- Name: tipo_vehiculo id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tipo_vehiculo ALTER COLUMN id SET DEFAULT nextval('public.tipo_vehiculo_id_seq'::regclass);


--
-- TOC entry 4825 (class 0 OID 16388)
-- Dependencies: 218
-- Data for Name: autos; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.autos (id, marca, modelo, anio, precio, id_tipo_vehiculo) FROM stdin;
4	Suzuki	Grand Vitara	2022	18500.00	1
5	Toyota	Hilux	2020	28000.00	2
6	Hyundai	i10	2013	8500.00	3
3	Kia	Sportage	2020	16500.00	1
1	Hyundai	i10	2013	7900.00	3
2	Chevrolet	Sail	2018	9800.00	1
8	Toyota	Yaris	2022	25000.00	1
9	Suzuki	Swift	2021	12900.00	3
\.


--
-- TOC entry 4829 (class 0 OID 16407)
-- Dependencies: 222
-- Data for Name: cliente; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.cliente (id, nombre, correo, telefono) FROM stdin;
1	Javier	javier@gmail.com	0981476892
2	Juan Pérez	juan.perez@mail.com	0991234567
3	María Flores	maria.f@mail.com	0987654321
\.


--
-- TOC entry 4830 (class 0 OID 16413)
-- Dependencies: 223
-- Data for Name: favoritos_cliente; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.favoritos_cliente (id_cliente, id_auto, fecha_agregado) FROM stdin;
1	1	2026-06-21 22:42:48.740373
1	3	2026-06-21 22:42:48.740373
2	3	2026-06-21 22:42:48.740373
\.


--
-- TOC entry 4832 (class 0 OID 16442)
-- Dependencies: 225
-- Data for Name: imagenes_auto; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.imagenes_auto (id, ruta_imagen, id_auto) FROM stdin;
\.


--
-- TOC entry 4827 (class 0 OID 16395)
-- Dependencies: 220
-- Data for Name: tipo_vehiculo; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.tipo_vehiculo (id, nombre) FROM stdin;
1	SUV
2	Camioneta
3	Hatchback
\.


--
-- TOC entry 4842 (class 0 OID 0)
-- Dependencies: 217
-- Name: autos_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.autos_id_seq', 9, true);


--
-- TOC entry 4843 (class 0 OID 0)
-- Dependencies: 221
-- Name: cliente_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.cliente_id_seq', 3, true);


--
-- TOC entry 4844 (class 0 OID 0)
-- Dependencies: 224
-- Name: imagenes_auto_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.imagenes_auto_id_seq', 1, false);


--
-- TOC entry 4845 (class 0 OID 0)
-- Dependencies: 219
-- Name: tipo_vehiculo_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.tipo_vehiculo_id_seq', 3, true);


--
-- TOC entry 4666 (class 2606 OID 16393)
-- Name: autos autos_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.autos
    ADD CONSTRAINT autos_pkey PRIMARY KEY (id);


--
-- TOC entry 4670 (class 2606 OID 16412)
-- Name: cliente cliente_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.cliente
    ADD CONSTRAINT cliente_pkey PRIMARY KEY (id);


--
-- TOC entry 4672 (class 2606 OID 16418)
-- Name: favoritos_cliente favoritos_cliente_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.favoritos_cliente
    ADD CONSTRAINT favoritos_cliente_pkey PRIMARY KEY (id_cliente, id_auto);


--
-- TOC entry 4674 (class 2606 OID 16447)
-- Name: imagenes_auto imagenes_auto_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.imagenes_auto
    ADD CONSTRAINT imagenes_auto_pkey PRIMARY KEY (id);


--
-- TOC entry 4668 (class 2606 OID 16400)
-- Name: tipo_vehiculo tipo_vehiculo_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.tipo_vehiculo
    ADD CONSTRAINT tipo_vehiculo_pkey PRIMARY KEY (id);


--
-- TOC entry 4675 (class 2606 OID 16401)
-- Name: autos fk_autos_tipo_vehiculo; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.autos
    ADD CONSTRAINT fk_autos_tipo_vehiculo FOREIGN KEY (id_tipo_vehiculo) REFERENCES public.tipo_vehiculo(id);


--
-- TOC entry 4676 (class 2606 OID 16424)
-- Name: favoritos_cliente fk_favoritos_autos; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.favoritos_cliente
    ADD CONSTRAINT fk_favoritos_autos FOREIGN KEY (id_auto) REFERENCES public.autos(id);


--
-- TOC entry 4677 (class 2606 OID 16419)
-- Name: favoritos_cliente fk_favoritos_cliente; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.favoritos_cliente
    ADD CONSTRAINT fk_favoritos_cliente FOREIGN KEY (id_cliente) REFERENCES public.cliente(id);


--
-- TOC entry 4678 (class 2606 OID 16448)
-- Name: imagenes_auto fk_imagenes_autos; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.imagenes_auto
    ADD CONSTRAINT fk_imagenes_autos FOREIGN KEY (id_auto) REFERENCES public.autos(id) ON DELETE CASCADE;


-- Completed on 2026-07-16 15:46:33

--
-- PostgreSQL database dump complete
--

\unrestrict zr1eDhFswndie7A1CoK5GTzc2exBq6Jo4218n1VMehoQLPqkj9PdIPSvxXeeHua

