/**
 * Asf planer detail body
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.lwplaner.detail.AsfPlanerDetailBody', {
	extend: 'HDSM.view.planer.detail.PlanerDetailBody',
	alias: 'widget.hdsmAsfPlanerDetailBody',

	requires: [
		'HDSM.view.lwplaner.detail.AsfPlanerDetailBodyViewModel'
	],

	viewModel: { type: 'hdsmAsfPlanerDetailBodyViewModel' },

});