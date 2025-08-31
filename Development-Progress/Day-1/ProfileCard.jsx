//today i started understanding about react props and how to use them in a component
//My task is to create a profile card component that takes in props for name, age, and occupation and displays them in a styled card format.
import React from 'react';
 function ProfileCard({name,age,occupation,HOBBY}){
     return(
          <div>
            <h1>Profile</h1>
               <p>Name:{name}</p>
               <p>Age: {age}</p>
               <p>Occupation: {occupation}</p>
               <p>Hobby: {HOBBY}</p>
          </div>
     );
}
export default function Gallery(){
    return(
         <>
          <ProfileCard name="manasa" age={19} occupation="STudent" HOBBY="Reading"/>
          <ProfileCard name="Nitya" age={20} occupation="Developer" HOBBY="Coding"/>
         </>
    );
}
//I have created a ProfileCard component that takes in props for name, age, occupation, and hobby and displays them in a styled card format.