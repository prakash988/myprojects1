/**
 * Lw planer detail body
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.lwplaner.detail.LwPlanerDetailBody', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBody',
	alias: 'widget.hdsmLwPlanerDetailBody',

	requires: [
		'HDSM.view.lwplaner.detail.LwPlanerDetailBodyViewModel'
	],

	viewModel: { type: 'hdsmLwPlanerDetailBodyViewModel' },

});