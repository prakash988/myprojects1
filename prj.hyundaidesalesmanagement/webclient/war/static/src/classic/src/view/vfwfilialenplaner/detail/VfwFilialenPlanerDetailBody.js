/**
 * Vfw planer detail body
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailBody', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBody',
	alias: 'widget.hdsmVfwFilialenPlanerDetailBody',

	requires: [
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailBodyViewModel'
	],

	viewModel: { type: 'hdsmVfwFilialenPlanerDetailBodyViewModel' },

});