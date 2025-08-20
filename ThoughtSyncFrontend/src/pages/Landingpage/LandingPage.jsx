import { useState, useEffect } from "react";
import Background from "../../components/layout/Background";
import Navbar from "../../components/layout/Navbar";
import Footer from "../../components/layout/Footer";
import Hero from "../../components/sections/hero";


export default function Landing() {
  const [isVisible, setIsVisible] = useState(false);

  useEffect(() => {
    setIsVisible(true);
  }, []);

  const handleGetStarted = () => {
    window.location.href = "/login";
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-900 via-purple-900 to-slate-900 text-white overflow-hidden relative">
      <Background />
      <Navbar />
      <Hero handleGetStarted={handleGetStarted} isVisible={isVisible} />   
      <Footer />
    </div>
  );
}
