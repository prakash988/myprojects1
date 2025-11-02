/**
 * Vfw planer detail body
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.vfwplaner.detail.VfwPlanerDetailBody', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBody',
	alias: 'widget.hdsmVfwPlanerDetailBody',

	requires: [
		'HDSM.view.vfwplaner.detail.VfwPlanerDetailBodyViewModel'
	],

	viewModel: { type: 'hdsmVfwPlanerDetailBodyViewModel' },

});