import React from 'react';
import { Container, Typography } from '@mui/material';

const InstructorDashboard = () => {
  return (
    <Container maxWidth="lg" sx={{ py: 8 }}>
      <Typography variant="h4" align="center" gutterBottom>
        Instructor Dashboard
      </Typography>
      <Typography variant="body1" align="center" color="text.secondary">
        Instructor dashboard coming soon...
      </Typography>
    </Container>
  );
};

export default InstructorDashboard;