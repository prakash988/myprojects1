/*
  Updates trophy images

  (c) 2019 Baader Computer, Simon Kohout
*/
    
update dre_responsive_image set width=90,height=110 where image_id in (61110,61010,3);
  
commit;  
