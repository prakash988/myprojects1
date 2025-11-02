/**
 * Localization Dialog Controller
 *
 * @author bretislav.kindl
 * @since 05.06.2023
 */
Ext.define('PSAFS.view.resource.localizationDialog.LocalizationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsLocalizationDialogController',

	requires: [
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.resource.localization.LocalizationITOModel'
	],

	uses: [
		'BC.i18n'
	],

	onRefresh: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			url = 'localization/readLocalizationDetail.json';

		let params = {
			resourceKeyId: vm.get('resourceKeyId')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.resource.localization.LocalizationDetailOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('dialogData', data);
					me.generateLocalizedValueListContainer(data.localizedValueList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {PSAFS.resource.localization.LocalizedValueOTO[]} localizedValueList
	 */
	generateLocalizedValueListContainer: function (localizedValueList) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			container = v.lookupReference('localizedValueListContainer');

		container.removeAll();

		//saving checkbox prefix to vm
		if (!Ext.isEmpty(localizedValueList)) {
			vm.set('localeIdPrefix', localizedValueList[0].localeId.split(":").slice(0, -1));
		}

		let localizedValueListItems = [];
		let i = 0;
		localizedValueList.forEach((item) => {
			let newItem = {
				xtype: 'bcTextField',
				fieldLabel: item.languageName + ' (' + item.languageIso2Code + ')',
				name: 'localizedValue-' + item.localeId.split(":").slice(-1),
				dataType: 'String',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				readOnly: true,
				value: item.value,
				labelWidth: 100,
				flex: 1,
				margin: '0 5 3 0',
			};
			localizedValueListItems.push(newItem);
			i++;
		});
		container.add(localizedValueListItems);
	},

	onCloseDialog: function () {
		const me = this,
			v = me.getView();
		v.destroy();
	},

	onCancel: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			url = 'localization/modifyLocalization.json';

		let params = me.createLocalizationITO();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	createLocalizationITO: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			data = vm.get('dialogData'),
			localizedValueListContainer = v.lookupReference('localizedValueListContainer').query('bcTextField');
		let ito = BC.utils.RecordUtils.getByTOMetadata(data, PSAFS.modelGen.resource.localization.LocalizationITOModel.metadata);
		ito.localizedValueList = me.parseLocalizedValueList(localizedValueListContainer, vm.get('localeIdPrefix'));
		return ito;
	},

	parseLocalizedValueList: function (data, idPrefix) {
		let localizedValueList = [];
		data.forEach((item) => {
			let newLocalizedValueITO = {
				localeId: [idPrefix.join(':'), item.getName().split('-').slice(-1)].join(':'),
				value: item.getValue()
		};
			localizedValueList.push(newLocalizedValueITO);
		});
		return localizedValueList;
	},
});