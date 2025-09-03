import './Counter.css';
import {useState} from 'react';

function Counter(){

    const[counter, setCounter] = useState(0);

    function increment(){
        setCounter(prv => prv + 1);
    }
    function decrement(){
        setCounter(prv => prv - 1);
    }

    return(    
        <div className="bg-container">
            <div className="sm-container">
                <span>{counter}</span>
                <div className='button-container'>
                    <button onClick={increment}>+</button>
                    <button onClick={decrement}>-</button>
                </div>
            </div>
        </div>
    );
}

export default Counter;