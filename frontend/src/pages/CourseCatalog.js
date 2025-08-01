import React from 'react';
import { Container, Typography, Box } from '@mui/material';

const CourseCatalog = () => {
  return (
    <Container maxWidth="lg" sx={{ py: 8 }}>
      <Typography variant="h4" align="center" gutterBottom>
        Course Catalog
      </Typography>
      <Typography variant="body1" align="center" color="text.secondary">
        Course listing and filtering coming soon...
      </Typography>
    </Container>
  );
};

export default CourseCatalog;