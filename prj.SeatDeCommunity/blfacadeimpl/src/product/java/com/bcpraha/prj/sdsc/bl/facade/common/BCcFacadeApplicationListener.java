package com.bcpraha.prj.sdsc.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.lang.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;


/**
 * <p>Title: {@link BCcFacadeApplicationListener}</p>
 * <p>Description: Facade application listener</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.9.2013 22:22:31
 * @version $Rev: 28 $
 *
 */
@Component
public class BCcFacadeApplicationListener implements ApplicationListener<ContextRefreshedEvent> {

	@Autowired
	private Authentication authentication;
	
	@Override
	public void onApplicationEvent(@NonNull ContextRefreshedEvent aEvent) {
		//SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_GLOBAL);
		SecurityContextHolder.getContext().setAuthentication(authentication);
	}

}
