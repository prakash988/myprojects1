/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.view.competition.TrophiesView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscTrophiesView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.TROPHIES,
	viewConfigurationUrl: 'trophies/readTrophiesView.json'
});