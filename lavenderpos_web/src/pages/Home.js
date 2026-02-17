import React from 'react';
import NavigationBar from '../components/NavigationBar';
import FooterBar from '../components/FooterBar';
import logo from '../static/logo.png';
import mascot from '../static/icon_full.jpeg';
import linux from '../static/linux.png';
import mac from '../static/mac.png';
import windows from '../static/windows.png';

const Home = () => {

    const handleDownloadWindows = () => {
        const fileUrl = `${process.env.PUBLIC_URL}/executables/lavenderpos_gui.zip`;
        const link = document.createElement('a');
        link.href = fileUrl;
        link.download = 'lavenderpos_windows.zip';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    };

    const handleDownloadLinux = () => {
        const fileUrl = `${process.env.PUBLIC_URL}/executables/lavenderpos_gui.zip`;
        const link = document.createElement('a');
        link.href = fileUrl;
        link.download = 'lavenderpos_linux.zip';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    };

    const handleDownloadMac = () => {
        const fileUrl = `${process.env.PUBLIC_URL}/executables/lavenderpos_gui.zip`;
        const link = document.createElement('a');
        link.href = fileUrl;
        link.download = 'lavenderpos_macos.zip';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    };

    

    return (
        <main>
            <NavigationBar />
            <section className='mt-16 mx-20 flex flex-col justify-center items-center lg:flex-row md:mx-48 md:mt-32'>
                <div className=''>
                    <img src={logo} alt="Logo" className='icon min-w-48 lg:min-w-96' />
                </div>
                <div className='mt-16 lg:mx-32'>
                    <p className='text-xl tracking-widest text-center'>All In One Point Of Sale System For Every Business Whether Large Or Small Even For The Non-Profit Usage</p>
                    <p className='text-center mt-3 lg:mt-10'>-LavenderPOS</p>
                    <div className='text-center flex justify-center space-x-10 mt-5 md:justify-end lg:mt-28'>
                        <a href='#download'>
                            <button className='p-4 bg-purple-400 rounded-xl hover:font-extrabold hover:bg-purple-200'>
                                Get Started
                            </button>
                        </a>
                    </div>
                </div>
            </section>

            <hr className='mt-20 mb-10 md:mt-28 md:mb-20' />

            <section id="download" className='download flex flex-col items-center'>
                <div className='mb-10'>
                    <img src={mascot} alt="mascot" className='min-w-48 mb-5 rounded-lg md:max-w-[1000px]' />
                </div>
                <div>
                    <p className='text-lg text-center mb-10 md:text-2xl'>
                        Download the Application
                    </p>
                    <div className='mt-5 flex space-x-10 md:space-x-20'>
                        <a onClick={handleDownloadWindows}><img src={windows} alt='windows' className='windows w-16 md:w-20 ' /></a>
                        <a onClick={handleDownloadLinux}><img src={linux} alt='linux' className='linux w-16 md:w-20 ' /></a>
                        <a onClick={handleDownloadMac}><img src={mac} alt='mac' className='mac w-16 md:w-20 ' /></a>
                    </div>
                </div>
            </section>


            <hr className='mt-20 mb-10 md:mt-28 md:mb-20' />

            <FooterBar />
        </main>
    );
};

export default Home;
