<!DOCTYPE html>
<html lang="en" class="dark scroll-smooth">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>CERVAN // PROGRAMMING 2 — Cervan Baricas Portfolio</title>

    <!-- Google Fonts: Orbitron, Rajdhani, Inter, JetBrains Mono -->
    <link rel="preconnect" href="https://fonts.googleapis.com" />
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&family=JetBrains+Mono:wght@400;600;700&family=Orbitron:wght@600;700;800;900&family=Rajdhani:wght@500;600;700&display=swap" rel="stylesheet" />

    <!-- Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>
    <script>
        tailwind.config = {
            darkMode: 'class',
            theme: {
                extend: {
                    fontFamily: {
                        display: ['Orbitron', 'sans-serif'],
                        tech: ['Rajdhani', 'sans-serif'],
                        sans: ['Inter', 'sans-serif'],
                        mono: ['JetBrains Mono', 'monospace'],
                    },
                    colors: {
                        obsidian: '#040711',
                        midnight: '#090F1E',
                        bayside: '#0066FF',
                        electric: '#00A3FF',
                        cyanNeon: '#00F0FF',
                        silverMeta: '#E2E8F0',
                        redline: '#FF2A55',
                    }
                }
            }
        };
    </script>

    <style>
        /* Base Midnight Theme & Scrollbar */
        body {
            background-color: #040711;
            color: #E2E8F0;
            font-family: 'Inter', sans-serif;
            overflow-x: hidden;
        }

        ::-webkit-scrollbar {
            width: 8px;
        }
        ::-webkit-scrollbar-track {
            background: #040711;
        }
        ::-webkit-scrollbar-thumb {
            background: linear-gradient(180deg, #0066FF, #00F0FF);
            border-radius: 9999px;
        }

        /* HUD Glassmorphism Panels */
        .hud-glass {
            background: linear-gradient(145deg, rgba(10, 17, 34, 0.88), rgba(4, 8, 18, 0.94));
            backdrop-filter: blur(18px);
            -webkit-backdrop-filter: blur(18px);
            border: 1px solid rgba(0, 240, 255, 0.24);
            box-shadow: 0 24px 64px rgba(0, 0, 0, 0.85), inset 0 1px 0 rgba(255, 255, 255, 0.08);
        }

        /* Tokyo Underground Night Scene */
        .tokyo-night-bg {
            background:
                radial-gradient(ellipse at 70% 44%, rgba(0, 102, 255, 0.28) 0%, rgba(0, 240, 255, 0.09) 38%, transparent 68%),
                radial-gradient(circle at 14% 20%, rgba(255, 42, 85, 0.16) 0%, transparent 40%),
                radial-gradient(circle at 88% 18%, rgba(0, 240, 255, 0.16) 0%, transparent 42%),
                linear-gradient(180deg, #03060E 0%, #070E20 55%, #040711 100%);
        }

        /* Wet Asphalt Reflection Surface */
        .wet-asphalt {
            background:
                linear-gradient(180deg, rgba(4, 7, 17, 0.1) 0%, rgba(0, 102, 255, 0.14) 50%, rgba(0, 240, 255, 0.2) 100%),
                repeating-linear-gradient(90deg, rgba(255, 255, 255, 0.025) 0px, rgba(255, 255, 255, 0.025) 2px, transparent 2px, transparent 32px);
        }

        .neon-glow-cyan {
            text-shadow: 0 0 22px rgba(0, 240, 255, 0.6), 0 0 46px rgba(0, 102, 255, 0.4);
        }

        .underglow-pool {
            background: radial-gradient(ellipse at center, rgba(0, 240, 255, 0.6) 0%, rgba(0, 102, 255, 0.35) 45%, transparent 75%);
            filter: blur(22px);
        }

        /* Scroll-Triggered Reveal Animations */
        .reveal-item {
            opacity: 0;
            transform: translateY(26px);
            transition: opacity 0.75s cubic-bezier(0.22, 1, 0.36, 1), transform 0.75s cubic-bezier(0.22, 1, 0.36, 1);
        }
        .reveal-item.is-visible {
            opacity: 1;
            transform: translateY(0);
        }

        /* Subtle Camera-like Breathing Motion on Hero Car */
        @keyframes cameraDrift {
            0%, 100% { transform: scale(1.01) translate3d(0px, 0px, 0); }
            50% { transform: scale(1.045) translate3d(-6px, -4px, 0); }
        }
        .hero-car-motion {
            animation: cameraDrift 8s ease-in-out infinite;
        }

        /* Animated Headlight & Neon Accent Pulse */
        @keyframes headlightPulse {
            0%, 100% { opacity: 0.55; transform: scale(1); }
            50% { opacity: 0.95; transform: scale(1.08); }
        }
        .headlight-flare {
            animation: headlightPulse 3.2s ease-in-out infinite;
        }

        /* Engine Rev Vibration Effect on Tachometer */
        @keyframes engineRevShake {
            0%, 100% { transform: translate(0, 0); box-shadow: 0 0 36px rgba(0, 240, 255, 0.35); }
            25% { transform: translate(-1.5px, 1px); box-shadow: 0 0 54px rgba(255, 42, 85, 0.65); }
            50% { transform: translate(1.5px, -1px); box-shadow: 0 0 46px rgba(0, 102, 255, 0.6); }
            75% { transform: translate(-1px, -1px); box-shadow: 0 0 58px rgba(255, 42, 85, 0.7); }
        }
        .rev-active {
            animation: engineRevShake 0.14s linear infinite;
        }

        /* Ignition Loader Transition */
        #ignitionOverlay {
            transition: opacity 0.7s ease, visibility 0.7s ease;
        }
        #ignitionOverlay.fade-out {
            opacity: 0;
            visibility: hidden;
            pointer-events: none;
        }
    </style>
</head>
<body class="antialiased selection:bg-cyanNeon selection:text-obsidian">

    <!-- =========================================================
         ENGINE IGNITION LOADING SEQUENCE OVERLAY
         ========================================================= -->
    <div id="ignitionOverlay" class="fixed inset-0 z-50 bg-[#03050C] flex flex-col items-center justify-center p-6 text-center">
        <div class="font-mono text-xs tracking-[0.28em] text-cyanNeon uppercase mb-3">
            RB26DETT ECU // PROGRAMMING 2 SYSTEM CHECK
        </div>
        <h2 class="font-display text-2xl sm:text-4xl font-black text-white tracking-wider mb-6">
            CERVAN <span class="text-cyanNeon">//</span> R34 SPEC
        </h2>

        <!-- Interactive Engine Start / Stop Push Button -->
        <button id="startEngineBtn" type="button" class="group relative w-28 h-28 rounded-full bg-gradient-to-b from-[#131D33] to-[#060B16] border-2 border-cyanNeon/60 shadow-[0_0_40px_rgba(0,240,255,0.3)] hover:shadow-[0_0_60px_rgba(255,42,85,0.65)] hover:border-redline transition flex flex-col items-center justify-center cursor-pointer">
            <span class="font-mono text-[10px] tracking-widest text-silverMeta/70 group-hover:text-white">ENGINE</span>
            <span class="font-display text-sm font-black text-cyanNeon group-hover:text-redline tracking-wider mt-0.5">START</span>
            <span class="w-6 h-1 rounded-full bg-redline mt-2 shadow-[0_0_10px_#FF2A55]"></span>
        </button>

        <div class="w-56 h-1.5 rounded-full bg-midnight overflow-hidden mt-6 border border-cyanNeon/20">
            <div id="ignitionProgress" class="h-full w-1/3 bg-gradient-to-r from-bayside via-cyanNeon to-redline transition-all duration-700"></div>
        </div>
        <p class="font-mono text-[11px] text-silverMeta/60 mt-3">INITIALIZING TELEMETRY &amp; PROG 2 REPOSITORY...</p>
    </div>

    <!-- =========================================================
         TOP NAVIGATION BAR
         ========================================================= -->
    <header class="sticky top-0 z-40 bg-[#040711]/85 backdrop-blur-xl border-b border-cyanNeon/20">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 h-16 flex items-center justify-between">
            <a href="#hero" class="flex items-center gap-3 group">
                <span class="w-9 h-9 rounded-xl bg-gradient-to-br from-bayside to-cyanNeon flex items-center justify-center font-display font-black text-obsidian text-sm shadow-lg shadow-bayside/40">
                    R34
                </span>
                <div>
                    <div class="font-display text-sm sm:text-base font-extrabold tracking-wider text-white group-hover:text-cyanNeon transition">
                        CERVAN <span class="text-cyanNeon">//</span> PROG 2
                    </div>
                    <div class="font-mono text-[10px] text-silverMeta/60 hidden sm:block">
                        1ST YEAR IT STUDENT • BAYSIDE EDITION
                    </div>
                </div>
            </a>

            <nav class="flex items-center gap-2 sm:gap-5 font-mono text-xs">
                <a href="#hero" class="px-2.5 py-2 rounded-lg text-silverMeta/80 hover:text-cyanNeon transition">01 // SKYLINE</a>
                <a href="#gauge" class="px-2.5 py-2 rounded-lg text-silverMeta/80 hover:text-cyanNeon transition">02 // CLUSTER</a>
                <a href="#about" class="px-2.5 py-2 rounded-lg text-silverMeta/80 hover:text-cyanNeon transition">03 // ABOUT</a>
                <a href="#activities" class="px-3 py-2 rounded-xl bg-bayside/25 border border-cyanNeon/40 text-cyanNeon hover:bg-bayside/40 transition font-bold">
                    04 // PROG 2
                </a>
            </nav>
        </div>
    </header>

    <!-- =========================================================
         01 // HERO SECTION — THE SKYLINE EXPERIENCE
         ========================================================= -->
    <section id="hero" class="relative min-h-[90vh] tokyo-night-bg flex items-center overflow-hidden pt-10 pb-16">
        <!-- Parallax Tokyo Neon Atmosphere & Vertical Kanji Signage -->
        <div id="tokyoParallax" class="pointer-events-none absolute inset-0 overflow-hidden">
            <!-- Tokyo Skyline Silhouette / Neon Grid -->
            <div class="absolute inset-x-0 bottom-0 h-44 wet-asphalt border-t border-cyanNeon/20"></div>
            <div class="hidden md:flex flex-col items-center gap-2 absolute left-6 top-16 px-2.5 py-4 rounded-xl bg-[#060C1A]/80 border border-redline/40 shadow-[0_0_25px_rgba(255,42,85,0.25)] font-mono text-xs text-redline tracking-widest">
                <span>湾</span><span>岸</span><span>深</span><span>夜</span><span>R</span><span>3</span><span>4</span>
            </div>
            <div class="hidden md:flex flex-col items-center gap-2 absolute right-6 top-20 px-2.5 py-4 rounded-xl bg-[#060C1A]/80 border border-cyanNeon/40 shadow-[0_0_25px_rgba(0,240,255,0.25)] font-mono text-xs text-cyanNeon tracking-widest">
                <span>東</span><span>京</span><span>疾</span><span>走</span><span>G</span><span>T</span><span>R</span>
            </div>
        </div>

        <div class="relative z-10 max-w-7xl mx-auto px-4 sm:px-6 w-full grid grid-cols-1 lg:grid-cols-12 gap-10 items-center">
            <!-- Left Hero Typography & CTAs -->
            <div class="lg:col-span-5 space-y-6 reveal-item is-visible">
                <div class="inline-flex items-center gap-2.5 px-3.5 py-1.5 rounded-full bg-bayside/20 border border-cyanNeon/40 font-mono text-xs text-cyanNeon">
                    <span class="w-2 h-2 rounded-full bg-cyanNeon animate-ping"></span>
                    <span>CERVAN • PROGRAMMING 2 PORTFOLIO</span>
                </div>

                <h1 class="font-display text-4xl sm:text-5xl xl:text-6xl font-black tracking-tight text-white leading-[1.06]">
                    WHEN I REST, <span class="text-transparent bg-clip-text bg-gradient-to-r from-electric via-cyanNeon to-white neon-glow-cyan">I RUST.</span>
                </h1>

                <p class="font-tech text-lg sm:text-xl font-semibold tracking-wide text-cyanNeon">
                    1st Year IT Student | Automotive Enthusiast | Poging Tao
                </p>

                <p class="text-silverMeta/80 text-sm sm:text-base leading-relaxed">
                    Welcome to my <span class="text-white font-semibold">Programming 2</span> showcase—inspired by midnight runs through Tokyo, underground JDM street culture, and the legendary Bayside Blue <span class="text-cyanNeon font-semibold">Nissan Skyline GT-R R34</span>.
                </p>

                <!-- Required Hero CTA Buttons -->
                <div class="flex flex-wrap items-center gap-4 pt-2">
                    <a href="#activities" class="px-6 py-3.5 rounded-xl bg-gradient-to-r from-bayside via-electric to-cyanNeon text-obsidian font-display text-xs sm:text-sm font-black tracking-wider uppercase shadow-[0_0_28px_rgba(0,240,255,0.4)] hover:brightness-110 transition">
                        PROG 2 ACTIVITIES
                    </a>
                    <a href="#about" class="px-6 py-3.5 rounded-xl hud-glass border border-cyanNeon/40 hover:border-cyanNeon text-white font-display text-xs sm:text-sm font-bold tracking-wider uppercase transition">
                        ABOUT ME
                    </a>
                </div>
            </div>

            <!-- Right Hero Centerpiece: Realistic Nissan Skyline GT-R R34 Showcase -->
            <div class="lg:col-span-7 reveal-item is-visible">
                <div class="hud-glass rounded-3xl p-3 sm:p-5 relative overflow-hidden">
                    <!-- Top Telemetry Header -->
                    <div class="flex flex-wrap items-center justify-between gap-2 mb-3 px-1 font-mono text-[11px]">
                        <span class="text-cyanNeon font-bold">CHASSIS // BNR34 NIGHT RUN SPEC</span>
                        <span class="text-silverMeta/70">SHUTO EXPRESSWAY • OVERPASS</span>
                    </div>

                    <!-- Realistic Nissan Skyline GT-R R34 Rear Night Photography Centerpiece -->
                    <div class="relative rounded-2xl overflow-hidden border border-cyanNeon/30 bg-[#050A16] group">
                        <img
                            src="https://images.unsplash.com/photo-1619767886558-efdc259cde1a?auto=format&fit=crop&w=1600&q=85"
                            alt="Nissan Skyline GT-R R34 at night with glowing red taillights and blue neon underglow"
                            class="w-full h-[300px] sm:h-[400px] lg:h-[440px] object-cover object-center hero-car-motion contrast-110 brightness-95"
                            onerror="this.onerror=null; this.src='https://placehold.co/1600x900/050A16/00F0FF?text=NISSAN+SKYLINE+GT-R+R34+%2F%2F+BNR34';"
                        />

                        <!-- Dark Overpass Vignette, Red Taillight Bloom & Electric Blue Underglow -->
                        <div class="pointer-events-none absolute inset-0 bg-gradient-to-t from-[#040711] via-[#040711]/15 to-[#03050C]/70"></div>
                        <div class="pointer-events-none absolute inset-x-0 bottom-0 h-28 bg-gradient-to-t from-bayside/40 via-cyanNeon/20 to-transparent mix-blend-screen"></div>

                        <!-- Subtle Glowing Red Quad-Taillight Ambient Flare -->
                        <div class="pointer-events-none absolute top-[45%] left-[22%] w-24 h-12 rounded-full bg-redline/35 blur-xl headlight-flare"></div>
                        <div class="pointer-events-none absolute top-[45%] right-[22%] w-24 h-12 rounded-full bg-redline/35 blur-xl headlight-flare"></div>

                        <!-- Neon Cyan Underglow Bar beneath Rear Diffuser -->
                        <div class="pointer-events-none absolute bottom-14 inset-x-12 sm:inset-x-20 h-4 rounded-full bg-cyanNeon/65 blur-lg headlight-flare"></div>

                        <!-- Bottom Live Spec Overlay -->
                        <div class="absolute bottom-3 inset-x-3 sm:bottom-4 sm:inset-x-4 flex flex-wrap items-center justify-between gap-2 px-4 py-2.5 rounded-xl bg-[#040711]/85 backdrop-blur-md border border-cyanNeon/30 font-mono text-[11px]">
                            <span class="text-white font-bold">NISSAN SKYLINE GT-R R34</span>
                            <span class="text-cyanNeon">QUAD RING LED • RB26DETT • AWD</span>
                        </div>
                    </div>

                    <!-- Electric Blue Underglow Reflection Pool -->
                    <div class="underglow-pool h-8 w-4/5 mx-auto -mt-2 rounded-full"></div>
                </div>
            </div>
        </div>
    </section>

    <!-- =========================================================
         02 // ANIMATED GT-R SPEEDOMETER & 10,000 RPM TACHOMETER
         ========================================================= -->
    <section id="gauge" class="py-16 sm:py-24 px-4 sm:px-6 max-w-7xl mx-auto reveal-item">
        <div id="clusterCard" class="hud-glass rounded-3xl p-6 sm:p-10 transition">
            <div class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4 mb-8">
                <div>
                    <div class="font-mono text-xs text-cyanNeon uppercase tracking-widest">02 // NISMO MFD INSTRUMENT CLUSTER</div>
                    <h2 class="font-display text-2xl sm:text-4xl font-black text-white mt-1">10,000 RPM TACHOMETER &amp; KM/H</h2>
                    <p class="text-xs sm:text-sm text-silverMeta/75 mt-1">
                        Hover, click the dial, or hit <span class="text-cyanNeon font-mono">REV ENGINE</span> to test throttle response.
                    </p>
                </div>

                <button id="revBtn" type="button" class="px-6 py-3.5 rounded-xl bg-gradient-to-r from-bayside via-electric to-redline text-white font-display text-xs font-black tracking-wider uppercase shadow-[0_0_25px_rgba(255,42,85,0.4)] hover:brightness-110 transition self-start sm:self-auto cursor-pointer">
                    REV ENGINE (9,500 RPM)
                </button>
            </div>

            <div class="grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
                <!-- Circular 0 - 10,000 RPM Gauge -->
                <div class="lg:col-span-7 flex justify-center">
                    <div id="dialHousing" class="relative w-full max-w-md aspect-square flex items-center justify-center rounded-full bg-gradient-to-b from-[#081022] to-[#03060E] border-2 border-cyanNeon/40 shadow-[0_0_50px_rgba(0,102,255,0.28)] p-4">
                        <!-- Glowing Blue & Red LED Shift Indicators -->
                        <div class="absolute top-6 flex items-center gap-2.5 z-10">
                            <span class="w-3 h-3 rounded-full bg-bayside shadow-[0_0_10px_#0066FF] transition-all" data-shift-led="1"></span>
                            <span class="w-3 h-3 rounded-full bg-cyanNeon shadow-[0_0_10px_#00F0FF] transition-all" data-shift-led="2"></span>
                            <span class="w-3 h-3 rounded-full bg-cyanNeon shadow-[0_0_10px_#00F0FF] transition-all" data-shift-led="3"></span>
                            <span class="w-3 h-3 rounded-full bg-redline shadow-[0_0_12px_#FF2A55] transition-all" data-shift-led="4"></span>
                            <span class="w-3 h-3 rounded-full bg-redline shadow-[0_0_14px_#FF2A55] transition-all" data-shift-led="5"></span>
                        </div>

                        <svg id="tachSvg" viewBox="0 0 360 360" class="w-full h-full cursor-pointer select-none" aria-label="Interactive Nissan Skyline GT-R 10,000 RPM Tachometer">
                            <defs>
                                <radialGradient id="dialFace" cx="50%" cy="50%" r="50%">
                                    <stop offset="0%" stop-color="#0E1A33" />
                                    <stop offset="76%" stop-color="#070E1D" />
                                    <stop offset="100%" stop-color="#03060E" />
                                </radialGradient>
                            </defs>

                            <!-- Outer Bezel & Redline Arc -->
                            <circle cx="180" cy="180" r="160" fill="url(#dialFace)" stroke="#00F0FF" stroke-opacity="0.32" stroke-width="2.5" />
                            <circle cx="180" cy="180" r="144" fill="none" stroke="#0066FF" stroke-opacity="0.4" stroke-width="1.5" />
                            <text x="180" y="118" text-anchor="middle" fill="#94A3B8" font-size="10" font-family="JetBrains Mono, monospace" letter-spacing="2">x1000 r/min</text>

                            <!-- Dynamic Ticks & Numbers 0 - 10 -->
                            <g id="tachTicks"></g>

                            <!-- Animated Needle -->
                            <g id="rpmNeedle" transform="rotate(-125 180 180)">
                                <polygon points="175,196 180,38 185,196" fill="#FF2A55" />
                                <circle cx="180" cy="180" r="16" fill="#050A15" stroke="#00F0FF" stroke-width="3" />
                                <circle cx="180" cy="180" r="5.5" fill="#00F0FF" />
                            </g>
                        </svg>

                        <!-- Digital KM/H & RPM Readout -->
                        <div class="absolute bottom-11 text-center pointer-events-none px-5 py-2 rounded-2xl bg-[#040711]/95 border border-cyanNeon/35 shadow-lg">
                            <div id="speedReadout" class="font-display text-3xl sm:text-4xl font-black text-white leading-none">0</div>
                            <div class="font-mono text-[10px] text-cyanNeon tracking-widest mt-1">KM/H</div>
                            <div id="rpmReadout" class="font-mono text-xs text-silverMeta/90 mt-0.5">1,000 RPM</div>
                        </div>
                    </div>
                </div>

                <!-- Right Dashboard Telemetry Readouts -->
                <div class="lg:col-span-5 grid grid-cols-2 gap-4 font-mono">
                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-5">
                        <div class="text-[11px] text-silverMeta/60">ACTIVE GEAR</div>
                        <div id="gearReadout" class="font-display text-3xl font-black text-cyanNeon mt-1">N</div>
                        <div class="text-[11px] text-silverMeta/50 mt-1">6-SPEED GETRAG</div>
                    </div>
                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-5">
                        <div class="text-[11px] text-silverMeta/60">TURBO BOOST</div>
                        <div id="boostReadout" class="font-display text-3xl font-black text-white mt-1">0.0</div>
                        <div class="text-[11px] text-cyanNeon mt-1">BAR PRESSURE</div>
                    </div>
                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-5">
                        <div class="text-[11px] text-silverMeta/60">STUDENT DRIVER</div>
                        <div class="font-display text-xl font-bold text-white mt-1">CERVAN</div>
                        <div class="text-[11px] text-silverMeta/60 mt-1">1ST YEAR IT</div>
                    </div>
                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-5">
                        <div class="text-[11px] text-silverMeta/60">SUBJECT MODULE</div>
                        <div class="font-display text-xl font-bold text-cyanNeon mt-1">PROG 2</div>
                        <div class="text-[11px] text-silverMeta/60 mt-1">ACTIVE BUILD</div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- =========================================================
         03 // ABOUT ME — STUDENT ATHLETE & JDM ENTHUSIAST PROFILE
         ========================================================= -->
    <section id="about" class="py-16 sm:py-24 px-4 sm:px-6 max-w-7xl mx-auto reveal-item">
        <div class="hud-glass rounded-3xl p-6 sm:p-10 space-y-10">
            <div class="grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
                <!-- Profile Picture Placeholder Card -->
                <div class="lg:col-span-4 flex flex-col items-center text-center">
                    <div class="relative w-40 h-40 sm:w-44 sm:h-44 rounded-3xl overflow-hidden border-2 border-cyanNeon/60 shadow-[0_0_35px_rgba(0,102,255,0.35)] bg-midnight">
                        <img
                            src="https://placehold.co/400x400/071124/00F0FF?text=CERVAN%0AIT+%26+ATHLETE"
                            alt="Cervan Profile Picture Placeholder"
                            class="w-full h-full object-cover"
                        />
                        <span class="absolute bottom-2 inset-x-2 py-1 rounded-lg bg-[#040711]/85 border border-cyanNeon/30 font-mono text-[10px] text-cyanNeon">
                            POGING TAO // SPEC-R
                        </span>
                    </div>
                    <h2 class="font-display text-2xl font-black text-white mt-4">CERVAN</h2>
                    <p class="font-mono text-xs text-cyanNeon mt-1">1ST YEAR IT STUDENT • ATHLETE • JDM ENTHUSIAST</p>
                </div>

                <!-- Personal Introduction & Animated Telemetry Stats -->
                <div class="lg:col-span-8 space-y-5">
                    <div class="font-mono text-xs text-cyanNeon uppercase tracking-widest">03 // DRIVER &amp; STUDENT COCKPIT</div>
                    <h3 class="font-display text-2xl sm:text-3xl font-bold text-white">
                        Discipline on the Court. Precision in Programming 2.
                    </h3>
                    <p class="text-silverMeta/85 text-sm sm:text-base leading-relaxed">
                        Hey! I'm <span class="text-cyanNeon font-semibold">Cervan</span>, a 1st Year Information Technology student, dedicated <span class="text-white font-semibold">student-athlete</span>, and die-hard <span class="text-cyanNeon font-semibold">JDM car enthusiast</span>. Guided by the mindset <em class="text-white">"When I rest, I rust,"</em> I bring the same competitive stamina from athletics and late-night Tokyo street racing inspiration into every <span class="text-cyanNeon font-semibold">Programming 2</span> lab activity and web build.
                    </p>

                    <!-- Glowing Info Cards: Interests & Achievements -->
                    <div class="grid grid-cols-1 sm:grid-cols-3 gap-4 font-mono text-xs">
                        <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-4">
                            <div class="text-cyanNeon font-bold">ATHLETE MINDSET</div>
                            <p class="text-silverMeta/75 mt-1 leading-relaxed">Consistent training, endurance, and clutch focus under pressure.</p>
                        </div>
                        <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-4">
                            <div class="text-cyanNeon font-bold">JDM PASSION</div>
                            <p class="text-silverMeta/75 mt-1 leading-relaxed">RB26 tuning culture, Bayside Blue R34 aesthetics, and Wangan night runs.</p>
                        </div>
                        <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-4">
                            <div class="text-cyanNeon font-bold">IT ACHIEVEMENTS</div>
                            <p class="text-silverMeta/75 mt-1 leading-relaxed">1st Year IT milestone tracker &amp; Programming 2 portfolio showcase.</p>
                        </div>
                    </div>

                    <!-- Animated Counters -->
                    <div class="grid grid-cols-3 gap-4 pt-1 font-mono">
                        <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-4">
                            <div class="text-[11px] text-silverMeta/60">PROG 2 LABS</div>
                            <div class="text-xl sm:text-2xl font-black text-cyanNeon mt-1"><span data-counter="12">0</span>+</div>
                        </div>
                        <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-4">
                            <div class="text-[11px] text-silverMeta/60">STAMINA INDEX</div>
                            <div class="text-xl sm:text-2xl font-black text-white mt-1"><span data-counter="100">0</span>%</div>
                        </div>
                        <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/25 p-4">
                            <div class="text-[11px] text-silverMeta/60">R34 REDLINE</div>
                            <div class="text-xl sm:text-2xl font-black text-cyanNeon mt-1"><span data-counter="9500">0</span></div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- RPM-Style Animated Progress Gauges for Skills -->
            <div class="pt-6 border-t border-cyanNeon/20">
                <div class="flex items-center justify-between mb-4">
                    <span class="font-mono text-xs text-cyanNeon uppercase tracking-widest">ECU TELEMETRY // SKILLS &amp; PROGRAMMING 2 PROFICIENCY</span>
                    <span class="font-mono text-[11px] text-silverMeta/60">BOOST GAUGE BARS</span>
                </div>

                <div class="grid grid-cols-1 md:grid-cols-2 gap-5 font-mono text-xs">
                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/20 p-4 space-y-2">
                        <div class="flex justify-between text-white"><span>JAVA / PROGRAMMING 2 LOGIC</span><span class="text-cyanNeon">92%</span></div>
                        <div class="h-3 rounded-full bg-obsidian p-0.5 border border-cyanNeon/20 overflow-hidden">
                            <div class="skill-bar h-full rounded-full bg-gradient-to-r from-bayside via-electric to-cyanNeon transition-all duration-1000" style="width: 0%" data-width="92%"></div>
                        </div>
                    </div>

                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/20 p-4 space-y-2">
                        <div class="flex justify-between text-white"><span>HTML5 &amp; SEMANTIC ARCHITECTURE</span><span class="text-cyanNeon">95%</span></div>
                        <div class="h-3 rounded-full bg-obsidian p-0.5 border border-cyanNeon/20 overflow-hidden">
                            <div class="skill-bar h-full rounded-full bg-gradient-to-r from-bayside via-electric to-cyanNeon transition-all duration-1000" style="width: 0%" data-width="95%"></div>
                        </div>
                    </div>

                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/20 p-4 space-y-2">
                        <div class="flex justify-between text-white"><span>CSS3 / TAILWIND &amp; JDM UI DESIGN</span><span class="text-cyanNeon">90%</span></div>
                        <div class="h-3 rounded-full bg-obsidian p-0.5 border border-cyanNeon/20 overflow-hidden">
                            <div class="skill-bar h-full rounded-full bg-gradient-to-r from-bayside via-electric to-cyanNeon transition-all duration-1000" style="width: 0%" data-width="90%"></div>
                        </div>
                    </div>

                    <div class="rounded-2xl bg-midnight/90 border border-cyanNeon/20 p-4 space-y-2">
                        <div class="flex justify-between text-white"><span>JAVASCRIPT &amp; PROBLEM SOLVING</span><span class="text-cyanNeon">88%</span></div>
                        <div class="h-3 rounded-full bg-obsidian p-0.5 border border-cyanNeon/20 overflow-hidden">
                            <div class="skill-bar h-full rounded-full bg-gradient-to-r from-bayside via-electric to-redline transition-all duration-1000" style="width: 0%" data-width="88%"></div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- =========================================================
         04 // FOLDER OF ACTIVITIES — PROGRAMMING 2 JDM SHOWROOM
         ========================================================= -->
    <section id="activities" class="py-16 sm:py-24 px-4 sm:px-6 max-w-7xl mx-auto reveal-item">
        <div class="flex flex-col md:flex-row md:items-end justify-between gap-4 mb-10">
            <div>
                <div class="font-mono text-xs text-cyanNeon uppercase tracking-widest">04 // JDM SHOWROOM DIRECTORY</div>
                <h2 class="font-display text-3xl sm:text-4xl font-black text-white mt-1">PROGRAMMING 2 ACTIVITIES</h2>
                <p class="text-silverMeta/75 text-sm sm:text-base mt-2 max-w-2xl">
                    Organized showroom folders for Cervan's <span class="text-cyanNeon font-semibold">Programming 2</span> coursework, lab exercises, and GitHub repository submissions.
                </p>
            </div>

            <a href="https://github.com/cervanbaricasgt/cervann.github.io" target="_blank" rel="noopener noreferrer" class="inline-flex items-center gap-2 px-5 py-3 rounded-xl bg-gradient-to-r from-bayside to-electric text-white font-mono text-xs font-bold tracking-wider shadow-lg shadow-bayside/30 hover:brightness-110 transition self-start md:self-auto">
                <span>OPEN GITHUB REPO</span>
                <span>↗</span>
            </a>
        </div>

        <!-- JDM Showroom Large Activity Folder Cards -->
        <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-7">
            <!-- Activity Folder 01 -->
            <article class="hud-glass rounded-3xl overflow-hidden border border-cyanNeon/25 hover:border-cyanNeon hover:-translate-y-1.5 transition-all duration-300 group flex flex-col">
                <div class="relative h-52 overflow-hidden bg-midnight">
                    <img
                        src="https://images.unsplash.com/photo-1619767886558-efdc259cde1a?auto=format&fit=crop&w=900&q=80"
                        alt="Nissan Skyline GT-R R34 Showcase"
                        class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                        onerror="this.onerror=null; this.src='https://placehold.co/800x450/071124/00F0FF?text=PROG+2+FOLDER+01';"
                    />
                    <div class="absolute inset-0 bg-gradient-to-t from-[#060B18] via-transparent to-transparent"></div>
                    <span class="absolute top-3 left-3 px-3 py-1 rounded-lg bg-[#040711]/85 border border-cyanNeon/40 font-mono text-[11px] text-cyanNeon">
                        FOLDER 01 // R34 SPEC
                    </span>
                </div>
                <div class="p-6 flex-1 flex flex-col justify-between space-y-5">
                    <div>
                        <h3 class="font-display text-lg font-bold text-white group-hover:text-cyanNeon transition">
                            prog2/01-control-structures/
                        </h3>
                        <p class="text-sm text-silverMeta/75 mt-2 leading-relaxed">
                            Conditional logic, nested decision trees, and menu-driven console simulations built for Programming 2 fundamentals.
                        </p>
                    </div>
                    <div class="space-y-4">
                        <div class="flex flex-wrap gap-2 font-mono text-[11px] text-cyanNeon">
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">JAVA</span>
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">CONDITIONALS</span>
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">PROG 2</span>
                        </div>
                        <a href="https://github.com/cervanbaricasgt/cervann.github.io/tree/main/prog2/01-control-structures" target="_blank" rel="noopener noreferrer" class="block text-center py-2.5 rounded-xl bg-midnight border border-cyanNeon/35 hover:bg-bayside hover:text-white font-mono text-xs font-bold text-cyanNeon transition">
                            OPEN ACTIVITY FOLDER →
                        </a>
                    </div>
                </div>
            </article>

            <!-- Activity Folder 02 -->
            <article class="hud-glass rounded-3xl overflow-hidden border border-cyanNeon/25 hover:border-cyanNeon hover:-translate-y-1.5 transition-all duration-300 group flex flex-col">
                <div class="relative h-52 overflow-hidden bg-midnight">
                    <img
                        src="https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?auto=format&fit=crop&w=900&q=80"
                        alt="JDM Night Street Runner Showcase"
                        class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                        onerror="this.onerror=null; this.src='https://placehold.co/800x450/071124/00F0FF?text=PROG+2+FOLDER+02';"
                    />
                    <div class="absolute inset-0 bg-gradient-to-t from-[#060B18] via-transparent to-transparent"></div>
                    <span class="absolute top-3 left-3 px-3 py-1 rounded-lg bg-[#040711]/85 border border-cyanNeon/40 font-mono text-[11px] text-cyanNeon">
                        FOLDER 02 // WANGAN LOOP
                    </span>
                </div>
                <div class="p-6 flex-1 flex flex-col justify-between space-y-5">
                    <div>
                        <h3 class="font-display text-lg font-bold text-white group-hover:text-cyanNeon transition">
                            prog2/02-loops-and-patterns/
                        </h3>
                        <p class="text-sm text-silverMeta/75 mt-2 leading-relaxed">
                            Iterative algorithms, nested loop matrix outputs, and algorithmic problem-solving exercises for Programming 2.
                        </p>
                    </div>
                    <div class="space-y-4">
                        <div class="flex flex-wrap gap-2 font-mono text-[11px] text-cyanNeon">
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">LOOPS</span>
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">ALGORITHMS</span>
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">PROG 2</span>
                        </div>
                        <a href="https://github.com/cervanbaricasgt/cervann.github.io/tree/main/prog2" target="_blank" rel="noopener noreferrer" class="block text-center py-2.5 rounded-xl bg-midnight border border-cyanNeon/35 hover:bg-bayside hover:text-white font-mono text-xs font-bold text-cyanNeon transition">
                            OPEN ACTIVITY FOLDER →
                        </a>
                    </div>
                </div>
            </article>

            <!-- Activity Folder 03 -->
            <article class="hud-glass rounded-3xl overflow-hidden border border-cyanNeon/25 hover:border-cyanNeon hover:-translate-y-1.5 transition-all duration-300 group flex flex-col">
                <div class="relative h-52 overflow-hidden bg-midnight">
                    <img
                        src="https://images.unsplash.com/photo-1544636331-e26879cd4d9b?auto=format&fit=crop&w=900&q=80"
                        alt="JDM Midnight Cockpit Showcase"
                        class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                        onerror="this.onerror=null; this.src='https://placehold.co/800x450/071124/00F0FF?text=PROG+2+FOLDER+03';"
                    />
                    <div class="absolute inset-0 bg-gradient-to-t from-[#060B18] via-transparent to-transparent"></div>
                    <span class="absolute top-3 left-3 px-3 py-1 rounded-lg bg-[#040711]/85 border border-cyanNeon/40 font-mono text-[11px] text-cyanNeon">
                        FOLDER 03 // DATA ARRAYS
                    </span>
                </div>
                <div class="p-6 flex-1 flex flex-col justify-between space-y-5">
                    <div>
                        <h3 class="font-display text-lg font-bold text-white group-hover:text-cyanNeon transition">
                            prog2/03-arrays-and-methods/
                        </h3>
                        <p class="text-sm text-silverMeta/75 mt-2 leading-relaxed">
                            Modular functions, 1D/2D array processing, sorting routines, and clean code structure for Programming 2 labs.
                        </p>
                    </div>
                    <div class="space-y-4">
                        <div class="flex flex-wrap gap-2 font-mono text-[11px] text-cyanNeon">
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">ARRAYS</span>
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">METHODS</span>
                            <span class="px-2.5 py-1 rounded-lg bg-bayside/20 border border-cyanNeon/30">GITHUB</span>
                        </div>
                        <a href="https://github.com/cervanbaricasgt/cervann.github.io/tree/main/prog2" target="_blank" rel="noopener noreferrer" class="block text-center py-2.5 rounded-xl bg-midnight border border-cyanNeon/35 hover:bg-bayside hover:text-white font-mono text-xs font-bold text-cyanNeon transition">
                            OPEN ACTIVITY FOLDER →
                        </a>
                    </div>
                </div>
            </article>
        </div>
    </section>

    <!-- =========================================================
         FOOTER
         ========================================================= -->
    <footer class="border-t border-cyanNeon/20 bg-[#03050C] py-8 px-4 sm:px-6 font-mono text-xs text-silverMeta/65">
        <div class="max-w-7xl mx-auto flex flex-col sm:flex-row items-center justify-between gap-4">
            <div>
                <span class="text-white font-bold">CERVAN</span> // 1st Year IT Student — <span class="text-cyanNeon">Programming 2</span>
            </div>
            <div>
                "WHEN I REST, I RUST." • BAYSIDE BLUE R34 EDITION
            </div>
        </div>
    </footer>

    <!-- =========================================================
         VANILLA JAVASCRIPT: IGNITION, PARALLAX, REVEAL & TACHOMETER
         ========================================================= -->
    <script>
        (function () {
            'use strict';

            /* 1. Engine Ignition Loading Sequence */
            const ignitionOverlay = document.getElementById('ignitionOverlay');
            const ignitionProgress = document.getElementById('ignitionProgress');
            const startEngineBtn = document.getElementById('startEngineBtn');

            if (ignitionProgress) {
                setTimeout(function () {
                    ignitionProgress.style.width = '100%';
                }, 150);
            }

            function launchDashboard() {
                if (!ignitionOverlay || ignitionOverlay.classList.contains('fade-out')) return;
                ignitionOverlay.classList.add('fade-out');
                // Sweep the tachometer needle on engine start
                triggerRev(8900, 1150);
                setTimeout(function () {
                    ignitionOverlay.style.display = 'none';
                }, 720);
            }

            if (startEngineBtn) {
                startEngineBtn.addEventListener('click', launchDashboard);
            }
            setTimeout(launchDashboard, 1900);

            /* 2. Subtle Parallax Scrolling on Tokyo Night Backdrop */
            const tokyoParallax = document.getElementById('tokyoParallax');
            window.addEventListener('scroll', function () {
                if (!tokyoParallax) return;
                const offset = Math.min(90, window.scrollY * 0.14);
                tokyoParallax.style.transform = 'translateY(' + offset.toFixed(1) + 'px)';
            }, { passive: true });

            /* 3. Scroll-Triggered Reveal, Counters & Skill Gauge Bars */
            const revealItems = document.querySelectorAll('.reveal-item');
            const revealObserver = new IntersectionObserver(function (entries) {
                entries.forEach(function (entry) {
                    if (!entry.isIntersecting) return;
                    entry.target.classList.add('is-visible');

                    // Animate numerical counters
                    entry.target.querySelectorAll('[data-counter]').forEach(function (counterEl) {
                        if (counterEl.dataset.done) return;
                        counterEl.dataset.done = '1';
                        const target = Number(counterEl.getAttribute('data-counter') || 0);
                        const start = performance.now();
                        const duration = 1000;
                        function updateCounter(now) {
                            const progress = Math.min(1, (now - start) / duration);
                            counterEl.textContent = Math.round(target * progress).toLocaleString();
                            if (progress < 1) requestAnimationFrame(updateCounter);
                        }
                        requestAnimationFrame(updateCounter);
                    });

                    // Animate ECU RPM skill bars
                    entry.target.querySelectorAll('.skill-bar').forEach(function (bar) {
                        const targetWidth = bar.getAttribute('data-width');
                        if (targetWidth) bar.style.width = targetWidth;
                    });
                });
            }, { threshold: 0.14 });

            revealItems.forEach(function (item) {
                revealObserver.observe(item);
            });

            /* 4. Realistic Nissan Skyline GT-R 0 - 10,000 RPM Tachometer */
            const tachTicks = document.getElementById('tachTicks');
            const rpmNeedle = document.getElementById('rpmNeedle');
            const rpmReadout = document.getElementById('rpmReadout');
            const speedReadout = document.getElementById('speedReadout');
            const gearReadout = document.getElementById('gearReadout');
            const boostReadout = document.getElementById('boostReadout');
            const revBtn = document.getElementById('revBtn');
            const dialHousing = document.getElementById('dialHousing');
            const tachSvg = document.getElementById('tachSvg');
            const shiftLeds = document.querySelectorAll('[data-shift-led]');

            // Generate major and minor dial ticks from 0 to 10 (x1000 RPM)
            if (tachTicks) {
                for (let step = 0; step <= 20; step++) {
                    const isMajor = step % 2 === 0;
                    const value = step / 2;
                    const angleDeg = -125 + (step / 20) * 250;
                    const rad = (angleDeg - 90) * (Math.PI / 180);

                    const innerR = isMajor ? 114 : 124;
                    const outerR = 136;
                    const x1 = 180 + innerR * Math.cos(rad);
                    const y1 = 180 + innerR * Math.sin(rad);
                    const x2 = 180 + outerR * Math.cos(rad);
                    const y2 = 180 + outerR * Math.sin(rad);

                    const tick = document.createElementNS('http://www.w3.org/2000/svg', 'line');
                    tick.setAttribute('x1', x1.toFixed(1));
                    tick.setAttribute('y1', y1.toFixed(1));
                    tick.setAttribute('x2', x2.toFixed(1));
                    tick.setAttribute('y2', y2.toFixed(1));
                    tick.setAttribute('stroke', value >= 8 ? '#FF2A55' : '#00F0FF');
                    tick.setAttribute('stroke-width', isMajor ? '2.6' : '1.4');
                    tachTicks.appendChild(tick);

                    if (isMajor) {
                        const tx = 180 + 93 * Math.cos(rad);
                        const ty = 180 + 93 * Math.sin(rad);
                        const label = document.createElementNS('http://www.w3.org/2000/svg', 'text');
                        label.setAttribute('x', tx.toFixed(1));
                        label.setAttribute('y', (ty + 4).toFixed(1));
                        label.setAttribute('text-anchor', 'middle');
                        label.setAttribute('fill', value >= 8 ? '#FF2A55' : '#E2E8F0');
                        label.setAttribute('font-size', '13');
                        label.setAttribute('font-weight', '700');
                        label.setAttribute('font-family', 'Orbitron, sans-serif');
                        label.textContent = String(value);
                        tachTicks.appendChild(label);
                    }
                }
            }

            let targetRpm = 1000;
            let currentRpm = 1000;
            let revTimeout = null;

            function setTargetRpm(rpm) {
                targetRpm = Math.max(0, Math.min(10000, rpm));
            }

            function triggerRev(peakRpm, holdMs) {
                setTargetRpm(peakRpm || 9500);
                if (dialHousing) dialHousing.classList.add('rev-active');
                clearTimeout(revTimeout);
                revTimeout = setTimeout(function () {
                    setTargetRpm(1000);
                    if (dialHousing) dialHousing.classList.remove('rev-active');
                }, holdMs || 1050);
            }

            if (revBtn) {
                revBtn.addEventListener('click', function () {
                    triggerRev(9500, 1100);
                });
            }

            if (tachSvg) {
                tachSvg.addEventListener('mouseenter', function () {
                    setTargetRpm(7200);
                });
                tachSvg.addEventListener('mouseleave', function () {
                    setTargetRpm(1000);
                    if (dialHousing) dialHousing.classList.remove('rev-active');
                });
                tachSvg.addEventListener('click', function () {
                    triggerRev(9600, 1000);
                });
            }

            // Smooth 60fps needle & telemetry interpolation loop
            function animateCluster() {
                currentRpm += (targetRpm - currentRpm) * 0.11;

                // Map 0 - 10,000 RPM across -125deg to +125deg
                const ratio = Math.max(0, Math.min(1, currentRpm / 10000));
                const angle = -125 + ratio * 250;

                if (rpmNeedle) {
                    rpmNeedle.setAttribute('transform', 'rotate(' + angle.toFixed(1) + ' 180 180)');
                }
                if (rpmReadout) {
                    rpmReadout.textContent = Math.round(currentRpm).toLocaleString() + ' RPM';
                }

                // Shift LEDs activation
                shiftLeds.forEach(function (led, idx) {
                    const threshold = 3200 + idx * 1300;
                    const active = currentRpm >= threshold;
                    led.style.opacity = active ? '1' : '0.24';
                    led.style.transform = active ? 'scale(1.3)' : 'scale(1)';
                });

                // Calculate speed (KM/H), gear, and twin-turbo boost
                const kph = Math.round(Math.max(0, (currentRpm - 1000) * 0.036));
                if (speedReadout) speedReadout.textContent = String(kph);

                if (boostReadout) {
                    const bar = Math.max(0, ((currentRpm - 2200) / 7300) * 1.45);
                    boostReadout.textContent = bar.toFixed(2);
                }

                if (gearReadout) {
                    if (kph < 6) gearReadout.textContent = 'N';
                    else if (kph < 60) gearReadout.textContent = '1';
                    else if (kph < 115) gearReadout.textContent = '2';
                    else if (kph < 170) gearReadout.textContent = '3';
                    else if (kph < 225) gearReadout.textContent = '4';
                    else if (kph < 275) gearReadout.textContent = '5';
                    else gearReadout.textContent = '6';
                }

                requestAnimationFrame(animateCluster);
            }

            animateCluster();
        })();
    </script>
</body>
</html>
