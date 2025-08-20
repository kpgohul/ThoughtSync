import { MessageCircle } from "lucide-react";

export default function Navbar() {
  return (
    <nav className="relative z-10 p-6 flex justify-between items-center">
      <div className="flex items-center space-x-3">
        <div className="w-10 h-10 bg-gradient-to-br from-purple-500 to-pink-500 rounded-xl flex items-center justify-center">
          <MessageCircle className="w-6 h-6 text-white" />
        </div>
        <span className="text-2xl font-bold bg-gradient-to-r from-purple-400 to-pink-400 bg-clip-text text-transparent">
          ThoughtSync
        </span>
      </div>
      {/* <div className="hidden md:flex space-x-8">
        <a href="#features" className="text-gray-300 hover:text-white transition-colors duration-300">Features</a>
        <a href="#about" className="text-gray-300 hover:text-white transition-colors duration-300">About</a>
        <a href="#contact" className="text-gray-300 hover:text-white transition-colors duration-300">Contact</a>
      </div> */}
    </nav>
  );
}
