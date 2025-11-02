/**
 * Vfw planer detail tab
 *
 * @author Ladislav Solana
 * @since 06-Mar-19
 */
Ext.define('HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailTab', {
	extend: 'HDSM.view.planer.detail.PlanerDetailTab',
	alias: 'widget.hdsmVfwFilialenPlanerDetailTab',

	requires: [
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailTabViewModel'
	],

	uses: [
		'HDSM.view.vfwfilialenplaner.detail.VfwFilialenPlanerDetailBody'
	],

	viewModel: { type: 'hdsmVfwFilialenPlanerDetailTabViewModel' },

	lazyItems: [
		{
			xtype: 'hdsmVfwFilialenPlanerDetailBody',
			lazyConfigName: 'detail',
			flex: 1
		}
	],
	title: HDSM.i18n.text.VFW_FILIALEN_XXXX,
	bind: {
		title: HDSM.i18n.text.VFW_FILIALEN + '-'
			+ '{haendlerHeaderData.' + HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata.hnummer.name + '}'
	},
});
