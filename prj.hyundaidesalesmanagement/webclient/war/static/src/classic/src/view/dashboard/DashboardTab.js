/**
 * Dashboard
 *
 * @author Sreeraj Rajappan
 * @since 06-07-2017
 */
Ext.define('HDSM.view.dashboard.DashboardTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmDashboardTab',

	requires: [
		'BC.component.dashboard.Dashboard',
		'HDSM.view.dashboard.DashboardTabController',
		'HDSM.view.dashboard.DashboardTabViewModel',
		'HDSM.EnumMetadata'
	],
	uses: [
		// following portlet "requires" are required, although IDEA says they are unused - they are referenced dynamically
		'HDSM.view.dashboard.LwPlanerPortlet',
		'HDSM.view.dashboard.ReportArchivPortlet',
		'HDSM.view.dashboard.VfwPlanerPortlet',
		// HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment //
		'HDSM.view.dashboard.FbcVfwPlanerPortlet',
		'HDSM.view.dashboard.MeineFzgPortlet',
		'HDSM.view.dashboard.RetailForecastingPortlet',
		'HDSM.view.dashboard.VfwFilialenPlanerPortlet',
		'HDSM.view.dashboard.MeineAnfragenPortlet',
		'HDSM.view.dashboard.KundenauftragsbankPortlet',
		'HDSM.view.dashboard.BluelinkAktivierungsratePortlet',
		'HDSM.view.dashboard.PenetrationsRatePortlet'
	],

	viewModel: {
		type: 'hdsmDashboardTabViewModel'
	},

	controller: 'hdsmDashboardTabController',

	title: 'Home',

	layout: 'fit',

	bodyPadding: '0 0 0 7',

	items: [
		{
			xtype: 'bcDashboard',
			reference: 'dashboard',
			maxColumns: 3,
			useAbsoluteColumnWidths: false,
			border: false,
			parts: function () {
				const parts = {};
				const cPortletTypes = HDSM.EnumMetadata.session.PortletType.constants;
				parts[cPortletTypes.RETAIL_FORECASTING.name] = 'hdsmRetailForecastingPortlet';
				parts[cPortletTypes.LW_PLANER.name] = 'hdsmLwPlanerPortlet';
				parts[cPortletTypes.REPORT_ARCHIVE.name] = 'hdsmReportArchivPortlet';
				parts[cPortletTypes.VFW_PLANER.name] = 'hdsmVfwPlanerPortlet';
				// HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment //
				parts[cPortletTypes.FBC_VFW_PLANER.name] = 'hdsmFbcVfwPlanerPortlet';
				parts[cPortletTypes.MEINE_FAHRZEUGE.name] = 'hdsmMeineFzgPortlet';
				parts[cPortletTypes.VFW_FILIALEN_PLANER.name] = 'hdsmVfwFilialenPlanerPortlet';
				parts[cPortletTypes.KUNDENAUFTRAGS_BANK.name] = 'hdsmKundenauftragsbankPortlet';
				parts[cPortletTypes.MEINE_ANFRAGEN.name] = 'hdsmMeineAnfragenPortlet';

				parts[cPortletTypes.BLUELINKAKTIVIERUNGSRATE.name] = 'hdsmBluelinkAktivierungsratePortlet';
				parts[cPortletTypes.PENETRATIONSRATE.name] = 'hdsmPenetrationsRatePortlet';
				return parts;
			}
		}
	],
	listeners: {
		render: 'onRender'
	}
});