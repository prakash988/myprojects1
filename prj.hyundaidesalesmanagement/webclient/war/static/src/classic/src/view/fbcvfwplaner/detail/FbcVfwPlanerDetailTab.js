/**
 * Fbc-Vfw planer detail tab
 *
 * @author Jakub Moravec
 * @since 19-Oct-21
 */
Ext.define('HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailTab', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTab',
	alias: 'widget.hdsmFbcVfwPlanerDetailTab',

	requires: [
		'HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailTabViewModel'
	],

	uses: [
		'HDSM.view.fbcvfwplaner.detail.FbcVfwPlanerDetailBody'
	],

	viewModel: { type: 'hdsmFbcVfwPlanerDetailTabViewModel' },

	lazyItems: [
		{
			xtype: 'hdsmFbcVfwPlanerDetailBody',
			lazyConfigName: 'detail',
			flex: 1
		}
	],
	title: HDSM.i18n.text.FBC_VFW_XXXX,
	bind: {
		title: HDSM.i18n.text.FBC_VFW + '-'
			+ '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}'
	},
});
