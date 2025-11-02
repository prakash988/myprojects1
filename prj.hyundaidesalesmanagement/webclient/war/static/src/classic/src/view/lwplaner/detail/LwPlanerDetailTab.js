/**
 * Lw planer detail tab
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.lwplaner.detail.LwPlanerDetailTab', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTab',
	alias: 'widget.hdsmLwPlanerDetailTab',

	requires: [
		'HDSM.view.lwplaner.detail.LwPlanerDetailTabViewModel'
	],

	uses: [
		'HDSM.view.lwplaner.detail.LwPlanerDetailBody'
	],
	viewModel: { type: 'hdsmLwPlanerDetailTabViewModel' },

	lazyItems: [
		{
			xtype: 'hdsmLwPlanerDetailBody',
			lazyConfigName: 'detail',
			flex: 1
		}
	],
	title: HDSM.i18n.text.lw.field.label.LW_XXXX,
	bind: {
		title: HDSM.i18n.text.lw.field.label.LW + '-'
			+ '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}'
	},
});