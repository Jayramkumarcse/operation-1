import React from 'react';
import {
  Box,
  Container,
  Typography,
  Button,
  Grid,
  Card,
  CardContent,
  CardMedia,
  Chip,
  useTheme,
  useMediaQuery
} from '@mui/material';
import {
  PlayArrow as PlayIcon,
  People as PeopleIcon,
  School as SchoolIcon,
  Star as StarIcon
} from '@mui/icons-material';
import { Link } from 'react-router-dom';
import { useQuery } from 'react-query';
import courseService from '../services/courseService';

const Home = () => {
  const theme = useTheme();
  const isMobile = useMediaQuery(theme.breakpoints.down('md'));

  const { data: popularCourses } = useQuery(
    'popularCourses',
    () => courseService.getPopularCourses({ size: 6 }),
    { staleTime: 5 * 60 * 1000 }
  );

  const { data: freeCourses } = useQuery(
    'freeCourses',
    () => courseService.getFreeCourses({ size: 4 }),
    { staleTime: 5 * 60 * 1000 }
  );

  const stats = [
    { icon: SchoolIcon, value: '10,000+', label: 'Students' },
    { icon: PlayIcon, value: '500+', label: 'Courses' },
    { icon: PeopleIcon, value: '100+', label: 'Instructors' },
    { icon: StarIcon, value: '4.8', label: 'Average Rating' }
  ];

  return (
    <Box>
      {/* Hero Section */}
      <Box
        sx={{
          background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
          color: 'white',
          py: { xs: 8, md: 12 },
          textAlign: 'center'
        }}
      >
        <Container maxWidth="lg">
          <Typography
            variant={isMobile ? 'h3' : 'h2'}
            component="h1"
            gutterBottom
            sx={{ fontWeight: 'bold', mb: 3 }}
          >
            Transform Your Future with
            <br />
            <Box component="span" sx={{ color: '#ffd700' }}>
              LearningEra
            </Box>
          </Typography>
          
          <Typography
            variant="h6"
            sx={{ mb: 4, opacity: 0.9, maxWidth: '600px', mx: 'auto' }}
          >
            Discover thousands of courses taught by expert instructors. 
            Learn at your own pace, anywhere, anytime.
          </Typography>

          <Box sx={{ mb: 6 }}>
            <Button
              component={Link}
              to="/courses"
              variant="contained"
              size="large"
              sx={{
                mr: 2,
                mb: { xs: 2, sm: 0 },
                backgroundColor: '#ffd700',
                color: 'black',
                fontWeight: 'bold',
                px: 4,
                py: 1.5,
                '&:hover': {
                  backgroundColor: '#ffed4e'
                }
              }}
            >
              Explore Courses
            </Button>
            
            <Button
              component={Link}
              to="/register"
              variant="outlined"
              size="large"
              sx={{
                borderColor: 'white',
                color: 'white',
                fontWeight: 'bold',
                px: 4,
                py: 1.5,
                '&:hover': {
                  borderColor: '#ffd700',
                  backgroundColor: 'rgba(255, 215, 0, 0.1)'
                }
              }}
            >
              Start Teaching
            </Button>
          </Box>

          {/* Stats */}
          <Grid container spacing={4} justifyContent="center">
            {stats.map((stat, index) => (
              <Grid item xs={6} sm={3} key={index}>
                <Box sx={{ textAlign: 'center' }}>
                  <stat.icon sx={{ fontSize: 40, mb: 1 }} />
                  <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 0.5 }}>
                    {stat.value}
                  </Typography>
                  <Typography variant="body2" sx={{ opacity: 0.8 }}>
                    {stat.label}
                  </Typography>
                </Box>
              </Grid>
            ))}
          </Grid>
        </Container>
      </Box>

      {/* Popular Courses Section */}
      <Container maxWidth="lg" sx={{ py: 8 }}>
        <Typography variant="h4" align="center" gutterBottom sx={{ fontWeight: 'bold', mb: 6 }}>
          Popular Courses
        </Typography>
        
        <Grid container spacing={4}>
          {popularCourses?.content?.slice(0, 6).map((course) => (
            <Grid item xs={12} sm={6} md={4} key={course.id}>
              <Card 
                component={Link}
                to={`/courses/${course.id}`}
                sx={{ 
                  height: '100%',
                  textDecoration: 'none',
                  transition: 'transform 0.3s',
                  '&:hover': {
                    transform: 'translateY(-4px)',
                    boxShadow: 4
                  }
                }}
              >
                <CardMedia
                  component="img"
                  height="200"
                  image={course.thumbnailImage || 'https://via.placeholder.com/400x200?text=Course+Image'}
                  alt={course.title}
                />
                <CardContent>
                  <Typography variant="h6" gutterBottom noWrap>
                    {course.title}
                  </Typography>
                  <Typography variant="body2" color="text.secondary" sx={{ mb: 2 }}>
                    {course.description}
                  </Typography>
                  <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                    <Chip
                      label={course.level}
                      size="small"
                      color="primary"
                      variant="outlined"
                    />
                    <Typography variant="h6" color="primary" sx={{ fontWeight: 'bold' }}>
                      {course.price > 0 ? `$${course.price}` : 'Free'}
                    </Typography>
                  </Box>
                </CardContent>
              </Card>
            </Grid>
          ))}
        </Grid>
        
        <Box sx={{ textAlign: 'center', mt: 4 }}>
          <Button
            component={Link}
            to="/courses"
            variant="outlined"
            size="large"
          >
            View All Courses
          </Button>
        </Box>
      </Container>

      {/* Free Courses Section */}
      {freeCourses?.content?.length > 0 && (
        <Box sx={{ backgroundColor: 'grey.50', py: 8 }}>
          <Container maxWidth="lg">
            <Typography variant="h4" align="center" gutterBottom sx={{ fontWeight: 'bold', mb: 6 }}>
              Free Courses
            </Typography>
            
            <Grid container spacing={4}>
              {freeCourses.content.slice(0, 4).map((course) => (
                <Grid item xs={12} sm={6} md={3} key={course.id}>
                  <Card 
                    component={Link}
                    to={`/courses/${course.id}`}
                    sx={{ 
                      height: '100%',
                      textDecoration: 'none',
                      transition: 'transform 0.3s',
                      '&:hover': {
                        transform: 'translateY(-2px)',
                        boxShadow: 3
                      }
                    }}
                  >
                    <CardMedia
                      component="img"
                      height="150"
                      image={course.thumbnailImage || 'https://via.placeholder.com/300x150?text=Free+Course'}
                      alt={course.title}
                    />
                    <CardContent>
                      <Typography variant="h6" gutterBottom noWrap>
                        {course.title}
                      </Typography>
                      <Chip
                        label="FREE"
                        size="small"
                        color="success"
                        sx={{ fontWeight: 'bold' }}
                      />
                    </CardContent>
                  </Card>
                </Grid>
              ))}
            </Grid>
          </Container>
        </Box>
      )}

      {/* CTA Section */}
      <Box sx={{ backgroundColor: 'primary.main', color: 'white', py: 8 }}>
        <Container maxWidth="md" sx={{ textAlign: 'center' }}>
          <Typography variant="h4" gutterBottom sx={{ fontWeight: 'bold' }}>
            Ready to Start Learning?
          </Typography>
          <Typography variant="h6" sx={{ mb: 4, opacity: 0.9 }}>
            Join thousands of students and start your journey today.
          </Typography>
          <Button
            component={Link}
            to="/register"
            variant="contained"
            size="large"
            sx={{
              backgroundColor: '#ffd700',
              color: 'black',
              fontWeight: 'bold',
              px: 4,
              py: 1.5,
              '&:hover': {
                backgroundColor: '#ffed4e'
              }
            }}
          >
            Get Started Now
          </Button>
        </Container>
      </Box>
    </Box>
  );
};

export default Home;