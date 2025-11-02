/**
 * Lw planer detail body viewmodel
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.lwplaner.detail.AsfPlanerDetailBodyViewModel', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBodyViewModel',
	alias: 'viewmodel.hdsmAsfPlanerDetailBodyViewModel',

	requires: [
		'HDSM.i18n',
		'HDSM.view.lwplaner.detail.AsfPlanerSchedulerData'
	],

	getSchData: function () {
		if (!this.get('schData')) {
			this.set('schData', Ext.create('HDSM.view.lwplaner.detail.AsfPlanerSchedulerData', { eventColors: this.get('eventColors') }));
		}
		return this.get('schData');
	},

	data: {
		/* LPTASK juraj.mosko 09.04.2019 9:15 move logic of planer specific rendering to specific planer controller */
		richtlinieLabelPrefix: HDSM.i18n.text.ASF_RICHTLINIE_MIND_
	}
});
