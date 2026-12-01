-- Content taken from the Beitu Connections Limited company profile PDF.
INSERT INTO company (id, name, tagline, established, address, po_box, phone1, phone2, email, website, about, mission) VALUES (
 1, 'Beitu Connections Limited', 'We build today, we grow to make tomorrow', '15 September 2023',
 'Mutungo - Kigo, opposite Serena Hotel', 'P.O. Box 127359, Kampala, Uganda', '+256 772 015366', '+256 705 256306',
 'beituconnections@gmail.com', 'www.beitu.org',
 'Beitu Connections Limited is a growing, limited company established in 2023. We aim to provide our clients with the highest level of professionalism, catering for their every need with integrity, transparency and flexibility, and paying careful attention to the most intricate details of every project.',
 'Our mission is to produce highly competitive work focusing on design visualization, using alternative media to give our clients the optimum experience in the journey from imagination to reality.
Our service offering is underpinned by selecting the highest quality management and operational staff, whom we continuously develop, monitor and reward by giving them world-class and appropriate tools, as well as technical and management support, to the full satisfaction and delight of our clients.');

INSERT INTO credentials (label, cred_value, sort_order) VALUES
 ('Company registration no.', '80034976194306', 1),
 ('Uganda Revenue Authority TIN', '1039740038', 2),
 ('PPDA registration no.', 'PRV/WKRS/SRVCS/26102007/OCT/26', 3),
 ('NSSF registration no.', 'NS045549', 4);

INSERT INTO team_members (name, role, sort_order) VALUES
 ('Tumwine Osbert', 'Managing Director', 1),
 ('Mugabe Kagumaho Devis', 'Director', 2),
 ('Nalikka Claire', 'Legal Adviser', 3),
 ('Kwesinga Willington', 'General Manager', 4),
 ('Nabasa Ivan', 'Chief Financial Officer', 5),
 ('Mirembe Loyce', 'HR & Administration Manager', 6),
 ('Oula Francis', 'Head of Projects', 7),
 ('Namusoke Mwajuma', 'HSSE Manager', 8);

INSERT INTO services (title, summary, details, image, sort_order, published) VALUES
 ('Technical Consultancy & Project Management', 'Consultancy and project management in ICT systems, civil works and power/electrical.',
  'ICT systems consultancy and project management
Civil works consultancy and project management
Power and electrical consultancy and project management
Technical site surveys', '/images/design-build.jpg', 1, TRUE),
 ('ICT Systems', 'Design, installation and support of modern ICT and security infrastructure.',
  'Data centre infrastructure design and implementation
LAN, VoIP and WAN infrastructure
Unified communication systems
ICT outsourced services
Workforce management systems
Security management systems: CCTV cameras, access control, time and attendance, automated gate systems, electric fence installations', '/images/network.jpg', 2, TRUE),
 ('Civil Works', 'Building, roads, bridges, drainage and structural works.',
  'General building construction
Bridges and drainage systems
Reinforced concrete works
Steel structures and prefabricated units
Roads and towers
Warehouses, malls, residentials, hospitals and renovations', '/images/bridge.jpg', 3, TRUE),
 ('Energy', 'Solar and wind plants, off-grid infrastructure and electrical works.',
  'Solar and wind plants and site preparation
Infrastructure for off-grid systems
Domestic and commercial electrical installations
Industrial installations
Generator supply, installation and maintenance', '/images/solar.jpg', 4, TRUE),
 ('Water Systems', 'Shallow wells, irrigation and borehole drilling.',
  'Shallow wells
Irrigation systems
Borehole drilling, testing and commissioning', '/images/water-drilling.jpg', 5, TRUE),
 ('Planning, Design & Architectural Drawings', 'Concept sketches, floor plans and design visualization for your project.',
  'Architectural drawings and floor plans
Steel structure concept sketches
Design visualization from imagination to reality', '/images/villa.jpg', 6, TRUE);

INSERT INTO projects (title, client, category, status, description, image, sort_order, published) VALUES
 ('Civil works, roads, telecom and ICT projects', 'Prand Engineering Limited', 'civil', 'COMPLETED',
  'Tilenga oil field development; construction of Hoima City Stadium; mechanized maintenance of unpaved national roads (Lot 23, Kasese); design and build for rehabilitation of Mukono-Kalagi-Kaunga and Bukolot-Njeru roads; telecom base stations (build to suit, Metro and Santa projects) for MTN and Airtel; design, installation and commissioning of a tier-3 cloud recovery data centre for NITA-U; extension of the Integrated Financial Management System (IFMS) for the Ministry of Finance.',
  '/images/hero-roads.jpg', 1, TRUE),
 ('Civil works', 'Sybyl Limited', 'civil', 'ONGOING', 'Civil works carried out under Sybyl Limited.', NULL, 2, TRUE),
 ('Residential apartments, Bugolobi', 'JFSS Real Estates', 'civil', 'ONGOING', 'Construction of residential apartments covering over 84 homes in Bugolobi, Kampala.', NULL, 3, TRUE),
 ('Computer maintenance & monitoring', 'Diamond Shipping Services', 'ict', 'ONGOING', 'Ongoing computer maintenance and monitoring services.', NULL, 4, TRUE),
 ('LAN cabling for NIRA offices', 'CWG Uganda', 'ict', 'COMPLETED', 'LAN cabling for the offices of the National Identification and Registration Authority (NIRA), delivered under CWG Uganda.', '/images/network.jpg', 5, TRUE),
 ('Excavation and construction works, Makerere University & LDC', 'Okra Engineering Services', 'civil', 'COMPLETED', 'Excavation and construction works for Makerere University and LDC.', NULL, 6, TRUE),
 ('Community boreholes, Kazo District', 'Keshinga Community Cell', 'energy', 'COMPLETED', 'Drilling, testing and commissioning of two boreholes for the community in Keshinga cell, Kazo District.', '/images/water-drilling.jpg', 7, TRUE),
 ('Bridge and drainage crossing', NULL, 'civil', 'FEATURED', 'Roads, bridges and drainage infrastructure.', '/images/bridge.jpg', 8, TRUE),
 ('Drainage pipe installation', NULL, 'civil', 'FEATURED', 'Drainage works with a focus on durability, functionality and timely execution.', '/images/drainage.jpg', 9, TRUE),
 ('Earthworks and piling', NULL, 'civil', 'FEATURED', 'Excavation, earthworks and piling for large building foundations.', '/images/earthworks.jpg', 10, TRUE),
 ('Steel structure and fabrication', NULL, 'civil', 'FEATURED', 'Steel structure and fabrication works.', '/images/steel.jpg', 11, TRUE),
 ('Design and building', NULL, 'design', 'FEATURED', 'Residential design visualization and building.', '/images/design-build.jpg', 12, TRUE),
 ('Residential design visualisation', NULL, 'design', 'FEATURED', 'Architectural visualisation of a modern residence.', '/images/villa.jpg', 13, TRUE),
 ('Solar and wind energy', NULL, 'energy', 'FEATURED', 'Solar and wind plants and off-grid infrastructure.', '/images/solar.jpg', 14, TRUE);
