/**
 * MainTabPanel
 *
 * @author Bretislav Kindl
 * @since 07.08.2022
 */
Ext.define('PSAFS.component.main.MainBodyBar', {
		extend: 'Ext.carousel.Carousel',
		alias: 'widget.psafsMainBodyBar',

		requires: [
			'Ext.layout.VBox',
			'PSAFS.view.financialApproval.FinancialApprovalTab' //needed for first startup
		],


		singleton: true,
		cls: 'main-body-bar',
		layout: {
			type: 'vbox'
		},
		bufferSize: 0,//fix for an Ext bug, that breaks app on item remove from carousel
		listeners: {
			datachanged: 'onDatachanged'
		},

		// config: {
		// 	/**
		// 	 * Defines max number of items that can be instantiated at the same time
		// 	 */
		// 	itemLimit: 10
		// },

		onDatachanged: function () {
			let me = this,
				numberOfItems = this.items.items.length,
				activeIndex = this.getActiveIndex();

			for (let y = 0; y < numberOfItems; y++) {
				if(y !== activeIndex){
					let page = me.getAt(y);
					if(page.getController() && typeof page.getController().onRefresh === 'function'){
						page.on('activate', 'onRefresh' ,page.getController() ,{single: true});
					}
				}
			}
		},

		beforeInitialize: function () {
			this.callParent(arguments);

			var me = this;

			// this.element.un({
			// 	// resize: 'onSizeChange',
			// 	dragstart: 'onDragStart',
			// 	drag: 'onDrag',
			// 	dragend: 'onDragEnd',
			// 	dragcancel: 'onDragEnd',
			// 	scope: me
			// });

			if (Ext.isIE) {
				// hack for IE: otherwise IE shows only each 3rd view
				this.setBufferSize(0);
			}
		},

		indicator: false,
		flex: { grow: 1 },

		onAfterRender: function () {
			this.fix_for_ext_7_2();
			this.activateView.apply(this, this.routeArgs);
			delete this.routeArgs;
		},

		openView: function (cfg) {
			let me = this,
				item = null,
				numberOfItems = this.items.items.length,
				activeIndex = this.getActiveIndex();

			this.setActiveItem(activeIndex);
			if (numberOfItems !== activeIndex + 1) {
				for (let y = numberOfItems - 1; y > activeIndex; y--) {
					this.removeAt(y);
				}
			}

			if (activeIndex >= 0) {
				Ext.apply(cfg, {
					showBackButton: true
				});
			}

			item = this.add(cfg);
			item.on('backevent', me.previous, me);
			item.on('scheduleitemsrefresh', me.scheduleItemsForRefresh, me);

			this.setChildRendered(true, item);
			this.setActiveItem(item);

			return item;
		},

		scheduleItemsForRefresh: function (){
			let i = 0;
			this.items.items.forEach((item) => {
				if(i !== this.getActiveIndex()){
					//item.on('activate', () => {this.onRefresh}, item, {single: true});
					if (item.lookupController() && item.lookupController().onRefresh){
						item.lookupController().onRefresh();
					}
				}
				i++;
			});
		},

		removeActualItem: function (view) {
			const numberOfItems = this.items.items.length,
				activeIndex = this.getActiveIndex();
			if (numberOfItems <= 1) {
				return;
			}
			this.setActiveItem(activeIndex - 1);
			this.removeAt(activeIndex);
			view.destroy();
		},
		/**
		 * In ExtJs 7.2 there has been changed/improved the calculation of component's visibility ("whenVisible" do something)
		 * It leads to situation that all lists (lists, grids, combobox's dropdowns) do not render its data/items/rows
		 * because carousel's "carouselItems" have property "rendered" set to false
		 * @see SEASC-1667
		 *
		 * This fix sets all carousel.carouselItems rendered=true
		 *
		 * @private
		 */
		fix_for_ext_7_2: function () {
			for (let i = 0; i < this.carouselItems.length; i++) {
				this.carouselItems[i].rendered = true;
			}
		}

	},

	function () {
		PSAFS.MainBodyBar = this;
		//this.openView({xtype: 'psafsFinancialApprovalTab'});
	}
);