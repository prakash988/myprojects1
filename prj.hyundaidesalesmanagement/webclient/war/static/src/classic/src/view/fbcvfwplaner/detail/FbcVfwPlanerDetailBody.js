/**
 * Vfw planer detail body
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailBody', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBody',
	alias: 'widget.hdsmFbcVfwPlanerDetailBody',

	requires: [
		'HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailBodyViewModel'
	],

	viewModel: { type: 'hdsmFbcVfwPlanerDetailBodyViewModel' },

});