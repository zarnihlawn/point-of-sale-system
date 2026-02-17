import React from 'react'


const NavigationBar = () => {
  return (
    <section className='NavigationBar flex justify-between items-center mt-5'>
      <div className=''>
        <h1 className='text-2xl font-extrabold md:text-3xl lg:text-4xl'>
          <a href='/'>LavenderPOS</a>
        </h1>
      </div>

    </section>
  )
}

export default NavigationBar