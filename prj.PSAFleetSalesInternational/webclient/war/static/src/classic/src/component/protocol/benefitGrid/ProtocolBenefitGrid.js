/**
 * Protocol Benefit Grid
 * - shared component
 *
 * @author petr.darbujan
 * @since 06.01.2023
 */
Ext.define('PSAFS.component.protocol.benefitGrid.ProtocolBenefitGrid', {
	extend: 'BC.component.grid.GridPanel',
	alias: 'widget.psafsProtocolBenefitGrid',

	requires: [
		'BC.utils.ClassicGridUtils',
		'PSAFS.component.Button',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridViewModel',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel'
	],

	viewModel: { type: 'psafsProtocolBenefitGridViewModel' },
	controller: /*  */ 'psafsProtocolBenefitGridController',

	config: {
		/**
		 * @cfg {PSAFS.protocol.base.ProtocolBenefitOTO[]} benefitList
		 */
		benefitList: null,

		/**
		 * @cfg {String} availableBenefitListUrl
		 */
		availableBenefitListUrl: null,

		/**
		 * @cfg {String} availableBenefitListExtraParams
		 */
		availableBenefitListExtraParams: null
	},

	sortable: false,
	sortableColumns: false,
	enableColumnMove: false,
	enableColumnResize: false,
	bind: {
		store: '{benefitListStore}',
		selection: '{selectedBenefitRecord}'
	},
	tbar: [
		PSAFS.component.Button.createButtonNew({
			handler: 'onBenefitAdd',
			modeBehavior: null,
			hidden: true,
			bind: {
				behavior: '{protocolBenefitCreateBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onBenefitDetail',
			modeBehavior: null,
			hidden: true,
			bind: {
				behavior: '{protocolBenefitDetailBtnBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDelete({
			handler: 'onBenefitRemove',
			modeBehavior: null,
			hidden: true,
			bind: {
				behavior: '{protocolBenefitRemoveBtnBehavior}'
			}
		}),
	],
	listeners: {
		itemdblclick: 'onBenefitDetail'
	},
	border: 1,
	columns: function () {
		const m = PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel.metadata,
			getCol = BC.utils.ClassicGridUtils.getColumnByType;

		return [

			getCol({
				text: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.grid.column.BENEFITNAME,
				metadata: m.benefitName,
				cellTooltip: true
			}),
			getCol({
				text: PSAFS.i18n.text.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTab.grid.column.DESCRIPTION,
				metadata: m.description,
				cellTooltip: true,
				flex: 1
			})
		]
	},

	updateBenefitList: function (newList) {
		for (let i = 0; i < newList.length; i++) {
			if (newList[i].benefitId === null) {
				delete newList[i].benefitId;
			}
		}
		this.getStore().loadRawData(newList);
	},

	updateMode: function (newMode) {
		this.getViewModel().set('mode', newMode);
	},

	/**
	 *
	 * @param {String} newUrl
	 */
	updateAvailableBenefitListUrl: function (newUrl) {
		this.getViewModel().set('availableBenefitListUrl', newUrl);
	},

	/**
	 *
	 * @param {Object | null} ExtraParams
	 */
	updateAvailableBenefitListExtraParams: function (newExtraParams) {
		this.getViewModel().set('availableBenefitListExtraParams', newExtraParams);
	},

	updatePermissionLevel: function (newPermissionLevel) {
		this.getViewModel().set('benefitListPermissionLevel', newPermissionLevel);
	}

});