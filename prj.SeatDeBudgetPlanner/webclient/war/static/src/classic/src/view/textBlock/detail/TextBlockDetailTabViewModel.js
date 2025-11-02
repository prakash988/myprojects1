/**
 * Text Block Detail Model
 *
 * @author bretislav.kindl
 * @since 16.09.2022
 */
Ext.define('SDBP.view.textBlock.detail.TextBlockDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpTextBlockDetailTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel'
	],

	stores: {
		keywordStore: {
			type: 'bcKeyValueStore',
			url: 'textBlock/getAvailableTocCategoryList.json',
			tContext: '{tContext}'
		}
	},

	formulas: {
		tabTitle: {
			//TODO PDA I18N
			bind: 'TB - {textBlockData.' + SDBP.modelGen.admin.planning.monetary.TocTextBlockDetailOTOModel.metadata.tocTextBlockCode.name + '}',
			get: function (val) {
				return val ? val : SDBP.i18n.text.view.textblock.detail.TextBlockDetail.TITLE;
			}
		}
	},

	data: {
		sourceTocTextBlockId: null,
		tocTextBlockId: null,
		textBlockData: null,
		tabMode: BC.utils.BehaviorUtils.modes.view,

		slaveTabPanelBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForViewOnly

	}
});