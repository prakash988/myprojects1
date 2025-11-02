/**
 * Anfrage browse tab controller

 */
Ext.define('HDSM.view.anfrage.browse.AnfrageBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmAnfrageBrowseTabController',

	uses: [
		'HDSM.modelGen.anfrage.AnfrageBrowseViewItemOTOModel'
	],


	//It manages Update button
	onRefresh: function () {
		this.getViewModel().getStore('anfrageStore').reload();
	},

	onNewAnfrage: function () {
		const me = this,
			view = me.getView();

		view.add(Ext.apply({
			viewModel: {
				data: {
					// ready to set something here
				}
			},
			listeners: {
				datachanged: function () {
					me.onRefresh.call(me);
				}
			}
		}, view.getWizardConfig())).show();
	},

	onOpenDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord');

		if (!selectedRecord) {
			return;
		}

		HDSM.view.main.MainTabPanel.openTab(
			Ext.apply({
					viewModel: {
						data: {
							idAnfrage: selectedRecord.getId(),
							//anfrageNr: selectedRecord.get(HDSM.modelGen.anfrage.AnfrageBrowseViewItemOTOModel.metadata.anfrageNr.name),
							anlass: selectedRecord.get(HDSM.modelGen.anfrage.AnfrageBrowseViewItemOTOModel.metadata.anlass.name),
							//idHaendler
							//istAnfrage
						}
					}
				},
				me.getView().getDetailConfig()));
	},

	// onResponseData: function (store, result) {
	// 	var vm = this.getViewModel(),
	// 		plCreateName = HDSM.ManualRechtMetadata.KULANZ.CREATE.name,
	// 		plCreateHdlName = HDSM.RechtMetadata.KULANZ.CREATE_BESTELLSTORNO_KULANZ_BY_HDL.name,
	// 		plReportName = HDSM.ManualRechtMetadata.KULANZ.REPORT.name,
	// 		plNultimodifyName = HDSM.RechtMetadata.KULANZ.MULTIMODIFY.name,
	// 		plContext = HDSM.modelGen.system.BrowseDataWithRechteOTOModel.metadata.rechte.name;
	//
	// 	vm.set(plCreateName, result[plContext][plCreateName]);
	// 	vm.set(plCreateHdlName, result[plContext][plCreateHdlName]);
	// 	vm.set(plReportName, result[plContext][plReportName]);
	// 	vm.set(plNultimodifyName, result[plContext][plNultimodifyName]);
	// 	vm.notify();
	//
	// 	vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
	// },

	//It manages refreshing browse grid when some record is changed or created withing detail tab
	// onRecordChange: function (dataChangedArgs) {
	// 	var me = this;
	// 	console.log('onRecordChange', dataChangedArgs);
	// 	if (Ext.isObject(dataChangedArgs)) {
	// 		//HDSM.utils.Grid.manageChangedRecord(me.lookupReference('browseGrid'), dataChangedArgs);
	// 	} else {
	// 		me.onRefresh.call(me);
	// 	}
	// },


});