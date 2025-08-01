import React from 'react';
import { Container, Typography, Paper, Box } from '@mui/material';

const Register = () => {
  return (
    <Container maxWidth="sm" sx={{ mt: 8, mb: 8 }}>
      <Paper elevation={3} sx={{ p: 4 }}>
        <Typography variant="h4" align="center" gutterBottom>
          Create Account
        </Typography>
        <Typography variant="body2" align="center" color="text.secondary">
          Registration form coming soon...
        </Typography>
      </Paper>
    </Container>
  );
};

export default Register;