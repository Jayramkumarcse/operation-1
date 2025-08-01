import React from 'react';
import { Container, Typography } from '@mui/material';

const Dashboard = () => {
  return (
    <Container maxWidth="lg" sx={{ py: 8 }}>
      <Typography variant="h4" align="center" gutterBottom>
        Dashboard
      </Typography>
      <Typography variant="body1" align="center" color="text.secondary">
        Student dashboard coming soon...
      </Typography>
    </Container>
  );
};

export default Dashboard;