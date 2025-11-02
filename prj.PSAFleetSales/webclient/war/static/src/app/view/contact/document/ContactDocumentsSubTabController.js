/**
 * ContactDocumentsSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 02-01-2018
 */
Ext.define('PSAFS.view.contact.document.ContactDocumentsSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsContactDocumentsSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.DataDocumentItemOTOModel'
	],

	onRender: function () {
		var vm = this.getViewModel();

		this.onRefresh(function () {
			// Link to the data invoking all necessary bindings
			vm.linkTo('contactDataLink', '{contactDetailData}');
		});

	},

	onRefresh: function () {
		var vm = this.getViewModel(),
			/**
			 * @type {PSAFS.contact.ContactDetailOTO}
			 */
			contactDetailData = vm.get('contactDetailData');

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

			vm.getStore('contactDocumentGridStore').setData(contactDetailData.contactDocumentList);
			vm.notify();

		}, this);
	},

	onNew: function () {
		var me = this,
			vm = me.getViewModel(),
			documentOTO = PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata,
			gridStore = vm.getStore('contactDocumentGridStore'),
			record = gridStore.getModel().create(),
			selection;

		record.set(documentOTO.dataDocumentId.name, null);
		record.set(documentOTO.description.name, null);
		record.set(documentOTO.keyword.name, null);
		record.set(documentOTO.document, null);

		vm.set('selectedRecord', record);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);

		selection = record.getData();
		me.loadDetail(selection, BC.utils.BehaviorUtils.modes.create);

		gridStore.insert(0, record);
		vm.notify();
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog(),
			gridStore = vm.getStore('contactDocumentGridStore'),
			selectedRecord = vm.get('selectedRecord');

		if (Ext.isEmpty(selectedRecord)) {
			BC.utils.MessageUtils.showNoRecordSelectedWarning({mandantContext: vm.get('mandantContext')});
			return;
		}

		Ext.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				gridStore.remove(selectedRecord);
				dlg.hide();
			}
		});
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		me.loadDetail(BC.utils.BehaviorUtils.modes.edit);
	},

	onDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getDocumentDialog(),
			dialogMode = vm.get('contactDetailTabMode') === BC.utils.BehaviorUtils.modes.edit ?
				BC.utils.BehaviorUtils.modes.edit : BC.utils.BehaviorUtils.modes.view;

		vm.set('dialogMode', dialogMode);
		dlg.setLoading(true);
		me.loadDetail(dialogMode);
	},

	loadDetail: function (mode) {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlgdata = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').getData(): null,
			modeLabel = mode === BC.utils.BehaviorUtils.modes.view ? BC.i18n.text.common.btn.details.LABEL :
				mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL : BC.i18n.text.common.btn.neu.LABEL,
			dlg = v.getDocumentDialog();

		dlg.setTitle(PSAFS.i18n.text.document.title.DOCUMENT + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(false);

		vm.set('documentDialogData', dlgdata);
		vm.notify();
	},

	onOk: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			gridStore = vm.getStore('contactDocumentGridStore'),
			dlg = v.getDocumentDialog(),
			documentOTO = PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata,
			form = dlg.getForm(),
			values = form.getValues(),
			dialogMode = vm.get('dialogMode'),
			record = vm.get('selectedRecord');

		if(dialogMode === BC.utils.BehaviorUtils.modes.view){
			dlg.hide();
			return;
		}

		if(vm.get('fileChanged')){
			BC.utils.ResourceUtils.insertDocument(form, function (aIdDocument, aText) {

				var documentData = { id: aIdDocument, text: aText };

				record.set(documentOTO.document.name, documentData);
				vm.set('documentName', aText);
				gridStore.fireEvent('refresh', gridStore);

			}, function () {    //failure function
				gridStore.remove(record);
				vm.set('selectedRecord', null);
			});

			vm.set('fileChanged', true);
		}

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			record.set(documentOTO.dataDocumentId.name, null);
		}

		record.set(documentOTO.description.name, values.description);
		record.set(documentOTO.keyword.name, values.keyword);

		gridStore.insert(0, record);
		dlg.hide();
	},

	onCloseDialog: function () {
		var me = this,
			vm = this.getViewModel(),
			v = me.getView(),
			record = vm.get('selectedRecord'),
			dialogMode = vm.get('dialogMode'),
			store = vm.getStore('contactDocumentGridStore'),
			dlg = v.getDocumentDialog();

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {

			store.remove(record);
		}
		if(dialogMode !== BC.utils.BehaviorUtils.modes.view){
			dlg.getForm().reset();
		}
		vm.set('selectedRecord', null);
		dlg.hide();
	},

	onUploadDisplayFieldRender: function (value) {
		if (value) {
			return BC.utils.LinkUtils.generateLink(value, BC.utils.ResourceUtils.downloadDocument.bind(null,
				'system/readDocument.downmedia',
				{ docId: this.getViewModel().get('documentId') },
				true, null, {mandantContext: this.getViewModel().get('mandantContext')}
			));
		}

		return BC.i18n.text.common.msg.noAttachedDocument.TEXT;
	},

	documentColumnRenderer: function (value, metaData, record) {
		var val = Ext.isObject(value) ? value.text : value,
			me = this,
			/** @type {PSAFS.common.DataDocumentItemOTO} data */
			data = record.getData();

		if (Ext.isEmpty(value) || value === 0) {
			metaData.tdStyle = '';
			return '';
		}
		else {
			return BC.utils.LinkUtils.generateLink(val, function () {
				BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia", {
					docId: data.document.id
				}, true, null, { mandantContext: me.getViewModel().get('mandantContext') })
			});
		}
	},

	onGridRowMove: function (grid, up) {
		var vm = this.getViewModel(),
			store = grid.getStore(),
			record = vm.get('selectedRecord'),
			rIndex = Ext.isEmpty(record) ? null : store.indexOf(record);

		rIndex += up ? -1 : 1;

		if (rIndex < 0 || rIndex > store.getCount()) {
			return;
		}

		store.remove(record);
		store.insert(rIndex, record);
		vm.set('selectedRecord', record);
	},

	onDocumentClick: function (value) {
		var me = this;
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null,
			{mandantContext: me.getViewModel().get('mandantContext')}
		);
	},

	onFileChange: function () {
		this.getViewModel().set('fileChanged', true);
	},

	onRemoveBtnClick: function () {
		var vm = this.getViewModel(),
			record = vm.get('selectedRecord');

		this.getViewModel().set('fileChanged', false);
		record.set(PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata.document.name, null);
		record.set(PSAFS.modelGen.common.DataDocumentItemOTOModel.metadata.dataDocumentId.name, null);
		vm.set('selectedRecord', record);
	}
});