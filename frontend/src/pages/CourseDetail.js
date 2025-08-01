import React from 'react';
import { Container, Typography } from '@mui/material';

const CourseDetail = () => {
  return (
    <Container maxWidth="lg" sx={{ py: 8 }}>
      <Typography variant="h4" align="center" gutterBottom>
        Course Details
      </Typography>
      <Typography variant="body1" align="center" color="text.secondary">
        Course detail page coming soon...
      </Typography>
    </Container>
  );
};

export default CourseDetail;