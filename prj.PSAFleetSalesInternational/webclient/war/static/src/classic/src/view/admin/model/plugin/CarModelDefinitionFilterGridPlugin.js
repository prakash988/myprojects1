/**
 * Selected Filter Buttons Grid Plugin
 * - adds segmentButtons into grid's top-toolbar as the available Context List will be known
 * - on 'toggle' grid's store is reloaded with param
 * - All is preconfigured - just add this plugin to the grid
 * - It puts the just selected param into the view model's data under the {@link #paramName} property
 *
 * @author bretislav.kindl
 * @since 13.01.2023
 */
Ext.define('PSAFS.view.admin.model.plugin.CarModelDefinitionFilterGridPlugin', {
	extend: 'Ext.AbstractPlugin',
	alias: 'plugin.psafsSelectedFilterButtonsGridPlugin',

	requires: [
		'Ext.button.Segmented',
		'Ext.toolbar.Toolbar'
	],

	config: {

		/**
		 * @cfg {String} selectedValue - current selected value {@link PSAFS.EnumMetadata.system.Mandant}
		 */
		selectedValue: null,

		/**
		 * @cfg {String} paramName - the name of request param used for the mandant value
		 */
		paramName: 'paramName',

		/**
		 * @cfg {Ext.button.Button} buttonConfig - config that will be applied on all segmented-buttons
		 */
		buttonConfig: null
	},

	init: function (grid) {
		if (!grid.isXType('grid')) {
			throw this.ptype + ' can be used on grids only!'
		}

		this.setCmp(grid);
		grid.on({ reconfigure: { fn: this.onReconfigure, scope: this, single: true } });
	},

	/**
	 * This function is called only once
	 * The main purpose is to add listeners on grid's store
	 * @param grid
	 * @param store
	 */
	onReconfigure: function (grid, store) {
		store.on('responsedata', this.onResponseData, this);
		store.on('beforeload', this.onStoreBeforeload, this);
	},

	/**
	 *
	 * @param {Ext.data.Store} store
	 * @param {Object} response
	 */
	onResponseData: function (store, response) {

		/** @type {PSAFS.admin.CarModelBrowseViewOTO}     */
		const data = response.data;
		if (data) {
			this.fixDefaultParams(store, data);
			this.manageToolbarButtons(data);
		}
	},

	onStoreBeforeload: function (store, operation) {
		if (this.getSelectedValue()) {
			operation.getParams()[this.getParamName()] = this.getCmp().lookupViewModel().get(this.getParamName()) ? this.getCmp().lookupViewModel().get(this.getParamName()) : this.getSelectedValue();
		}
	},


	onToggle: function (segmented, button, isPressed) {
		if (isPressed) {
			this.setSelectedValue(button.name);
			button.lookupViewModel().set(this.getParamName(), this.getSelectedValue());
			this.doSelectedValueChanged(this.getSelectedValue(), this.getCmp());
		}
	},

	/**
	 * The request param is dynamic - BL calculate it in the response.
	 * We need to put this calculated value into store.proxy to be available for others (e.g. grid plugins: export, transactionalSelection)
	 * @param {Ext.data.Store} store
	 * @param {PSAFS.admin.CarModelBrowseViewOTO} context
	 */
	fixDefaultParams: function (store, context) {
		store.getProxy().extraParams[this.getParamName()] = context.carModelDefinitionTypeFilter.id;
		this.getCmp().lookupViewModel().set(this.getParamName(), context.carModelDefinitionTypeFilter.id);
	},


	/**
	 * Adds the segmentedButton into grid's top-toolbar if doesn't exist as the context is known
	 * @param {PSAFS.admin.CarModelBrowseViewOTO} context
	 */
	manageToolbarButtons: function (context) {
		const grid = this.getCmp(),
			segmentedButton = grid.down('segmentedbutton[name=segmentedButtonsContext]');

		if(context.availableCarModelDefinitionTypeFilterList && context.availableCarModelDefinitionTypeFilterList.length < 2){
			return;
		}

		if (!segmentedButton && context.availableCarModelDefinitionTypeFilterList && context.availableCarModelDefinitionTypeFilterList.length) {
			const segmentedButtonConfig = Ext.apply(
				{},
				{
					xtype: 'segmentedbutton',
					name: 'segmentedButtonsContext',
					listeners: {
						toggle: { fn: this.onToggle, scope: this }
					},
					items: []
				},
				this.getButtonConfig()
			);

			/** @type {BC.KeyValueOTO} */
			let item;
			for (let c = 0; c < context.availableCarModelDefinitionTypeFilterList.length; c++) {
				item = context.availableCarModelDefinitionTypeFilterList[c];
				segmentedButtonConfig.items.push({
					text: item.text,
					name: item.id,
					value: item.id,
					ui: 'segmented-filter-button',
					width: 115,
					pressed: (context.carModelDefinitionTypeFilter ? (item.id === context.carModelDefinitionTypeFilter.id) : false)
				});
			}

			const toolbarItems = [
				'-',
				segmentedButtonConfig
			];


			const tt = grid.getDockedItems('toolbar[dock="top"]');

			if (tt.length > 0) {
				// Insert last before the `fill`...
				// In case there is no `fill` the index is `-1`. This means the insert method will insert the items last.
				const i = tt[0].items.findIndexBy(function (item) {
					return item.isFill;
				});
				tt[0].insert(i, toolbarItems);
			} else {
				grid.addDocked({
					xtype: 'toolbar',
					dock: 'top',
					items: toolbarItems
				});
			}
		} else if (segmentedButton && context.availableCarModelDefinitionTypeFilterList && context.availableCarModelDefinitionTypeFilterList.length) {
			segmentedButton.setValue(context.carModelDefinitionTypeFilter.id);
			this.setSelectedValue(context.carModelDefinitionTypeFilter.id);
		}
	},

	/**
	 * Function to be overwritten based on the needs of specific implementation
	 * @param {String} selectedValue
	 * @param {Ext.grid.Panel} grid
	 */
	doSelectedValueChanged: function (selectedValue, grid){
		this.getCmp().getStore().reload();
	}

});