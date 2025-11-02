/**
 * Vfw planer detail body viewmodel
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailBodyViewModel', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBodyViewModel',
	alias: 'viewmodel.hdsmVfwFilialenPlanerDetailBodyViewModel',

	requires: [
		'HDSM.i18n',
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerSchedulerData'
	],

	getSchData: function () {
		if (!this.get('schData')) {
			this.set('schData', Ext.create('HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerSchedulerData', { eventColors: this.get('eventColors') }));
		}
		return this.get('schData');
	},

	data: {
		/* LPTASK juraj.mosko 09.04.2019 9:15 move logic of planer specific rendering to specific planer controller */
		richtlinieLabelPrefix: HDSM.i18n.text.VFW_RICHTLINIE_MIND_,
		indentedModelGruppeLabelPrefix: HDSM.i18n.text.DAVON
	}
});
