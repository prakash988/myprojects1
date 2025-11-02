/**
 * Home view
 *
 * @author Petr Darbujan
 * @since 11-12-2018
 */
Ext.define('SDSC.community.view.HomeView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscHomeView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.HOME,

	viewConfigurationUrl: 'login/readHomeViewConfiguration.json',
	refreshConfigurationOnShow: true
});