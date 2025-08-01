import React from 'react';
import { Box, Container, Typography, Grid, Link } from '@mui/material';
import { School as SchoolIcon } from '@mui/icons-material';

const Footer = () => {
  return (
    <Box
      component="footer"
      sx={{
        backgroundColor: 'primary.main',
        color: 'white',
        mt: 'auto',
        py: 4,
      }}
    >
      <Container maxWidth="lg">
        <Grid container spacing={4}>
          <Grid item xs={12} md={6}>
            <Box sx={{ display: 'flex', alignItems: 'center', mb: 2 }}>
              <SchoolIcon sx={{ mr: 1 }} />
              <Typography variant="h6" component="div" sx={{ fontWeight: 'bold' }}>
                LearningEra
              </Typography>
            </Box>
            <Typography variant="body2" sx={{ mb: 2 }}>
              Your gateway to online learning excellence. Discover, learn, and grow with our comprehensive course platform.
            </Typography>
          </Grid>
          
          <Grid item xs={12} md={6}>
            <Typography variant="h6" gutterBottom>
              Quick Links
            </Typography>
            <Box>
              <Link href="/" color="inherit" sx={{ display: 'block', mb: 1, textDecoration: 'none' }}>
                Home
              </Link>
              <Link href="/courses" color="inherit" sx={{ display: 'block', mb: 1, textDecoration: 'none' }}>
                Browse Courses
              </Link>
              <Link href="/register" color="inherit" sx={{ display: 'block', mb: 1, textDecoration: 'none' }}>
                Become an Instructor
              </Link>
            </Box>
          </Grid>
        </Grid>
        
        <Box sx={{ borderTop: '1px solid rgba(255,255,255,0.2)', mt: 4, pt: 2 }}>
          <Typography variant="body2" align="center">
            © 2024 LearningEra. All rights reserved.
          </Typography>
        </Box>
      </Container>
    </Box>
  );
};

export default Footer;