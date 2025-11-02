/**
 * Asf planer detail tab
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.lwplaner.detail.AsfPlanerDetailTab', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTab',
	alias: 'widget.hdsmAsfPlanerDetailTab',

	requires: [
		'HDSM.view.lwplaner.detail.AsfPlanerDetailTabViewModel'
	],

	uses: [
		'HDSM.view.lwplaner.detail.AsfPlanerDetailBody'
	],
	viewModel: { type: 'hdsmAsfPlanerDetailTabViewModel' },

	lazyItems: [
		{
			xtype: 'hdsmAsfPlanerDetailBody',
			lazyConfigName: 'detail',
			flex: 1
		}
	],
	title: HDSM.i18n.text.LW_FIELD_LABEL_ASF_XXXX,
	bind: {
		title: HDSM.i18n.text.LW_FIELD_LABEL_ASF + '-'
			+ '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}'
	},
});
