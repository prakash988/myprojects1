/**
 *
 * @author adam.dressler
 * @since 16.01.2019
 */
Ext.define('SDSC.community.view.ParticipationView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscParticipationView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.PARTICIPATION,

	viewConfigurationUrl: 'participation/readParticipationViewConfiguration.json'
});