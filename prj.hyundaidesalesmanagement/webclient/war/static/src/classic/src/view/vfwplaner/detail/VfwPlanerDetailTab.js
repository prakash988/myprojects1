/**
 * Vfw planer detail tab
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.vfwplaner.detail.VfwPlanerDetailTab', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTab',
	alias: 'widget.hdsmVfwPlanerDetailTab',

	requires: [
		'HDSM.view.vfwplaner.detail.VfwPlanerDetailTabViewModel'
	],

	uses: [
		'HDSM.view.vfwplaner.detail.VfwPlanerDetailBody'
	],

	viewModel: { type: 'hdsmVfwPlanerDetailTabViewModel' },

	lazyItems: [
		{
			xtype: 'hdsmVfwPlanerDetailBody',
			lazyConfigName: 'detail',
			flex: 1
		}
	],
	title: HDSM.i18n.text.VFW_XXXX,
	bind: {
		title: HDSM.i18n.text.VFW + '-'
			+ '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}'
	},
});
