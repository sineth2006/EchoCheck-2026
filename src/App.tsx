
import { Intro } from './components/Intro';
import { SignUp } from './components/auth/SignUp';
import { UserView } from './components/User/UserView';
import { UserEdit } from './components/User/UserEdit';
import { NavBar } from './components/NavBar/NavBar';
import { Navigate, Route, Routes } from 'react-router-dom';
import { LogIn } from './components/auth/Login';
import { AuthProvider } from './components/auth/AuthProvider';
import { NotFound } from './components/other/NotFound';
function App() {
  return (
       <>
      <AuthProvider>
        <NavBar />
        <Routes>
          <Route path='/' element={<LogIn />} />
          <Route path='/sign-up' element={<SignUp />} />
          <Route path='/sign-in' element={<LogIn />} />
          <Route path='/users' element={<UserView />} />
          <Route path='/404' element={<NotFound />} />
          <Route path='*' element={<Navigate to="/404" replace/>} />

        </Routes>
      </AuthProvider>

    </>
  )
}

export default App;
