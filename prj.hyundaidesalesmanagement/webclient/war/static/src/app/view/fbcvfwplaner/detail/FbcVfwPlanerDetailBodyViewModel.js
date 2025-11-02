/**
 * Fbc-Vfw planer detail body viewmodel
 *
 * @author Jakub Moravec
 * @since 19-Oct-21
 */
Ext.define('HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailBodyViewModel', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBodyViewModel',
	alias: 'viewmodel.hdsmFbcVfwPlanerDetailBodyViewModel',

	requires: [
		'HDSM.i18n',
		'HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerSchedulerData'
	],

	getSchData: function () {
		if (!this.get('schData')) {
			this.set('schData', Ext.create('HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerSchedulerData', { eventColors: this.get('eventColors') }));
		}
		return this.get('schData');
	},

	data: {
		/* LPTASK juraj.mosko 09.04.2019 9:15 move logic of planer specific rendering to specific planer controller */
		richtlinieLabelPrefix: HDSM.i18n.text.FBC_VFW_RICHTLINIE_MIND,
		indentedModelGruppeLabelPrefix: HDSM.i18n.text.DAVON
	}
});
