/**
 * Main controller that serves as a router as well. Has to be in classic since routing will be toolkit specific.
 *
 * @author jan.milota
 * @since 29.09.2016
 */
Ext.define('SDSC.view.slotmachine.main.SlotMachineMainController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSlotMachineMainController',

	requires: [
		'SDSC.view.slotmachine.SlotMachine',
		'SDSC.view.slotmachine.config.SlotMachineConfiguration'
	],


	uses: [
		'Ext.util.Base64',
		'Ext.util.History'

	],

	routes: (function () {

		var routes = {},
			addBase64Route = function (url, handler) {
				routes[url] = handler;
				routes[url + '/:params'] = {
					action: handler,
					conditions: { ':params': '((?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?)' }
				};
			};

		addBase64Route('slotMachine', 'onSlotMachine');
		addBase64Route('slotMachineConfig', 'onSlotMachineConfig');

		return routes;
	})(),

	onSlotMachine: function (params) {
		this.activateTab({ xtype: 'sdscSlotMachine' }, params);
	},
	onSlotMachineConfig: function (params) {
		this.activateTab({ xtype: 'sdscSlotMachineConfiguration' }, params);
	},

	tabCacheHead: null,
	tabBufferSize: 10,

	activateTab: function (tab, params) {

		var data = params ? Ext.JSON.decode(Ext.util.Base64.decode(params)) : {},
			i = -1, t, prev;

		t = this.tabCacheHead;
		while (t) {
			if (t.rawParams === params && t.tab.xtype === tab.xtype) {
				if (prev) {
					prev.next = t.next;
					t.next = this.tabCacheHead;
					this.tabCacheHead = t;
				}
				t.tab.getViewModel().set(data);
				t = SDSC.MainTabPanel.setActiveTab(t.tab);
				return t;
			}
			prev = t;
			t = t.next;
		}
		t = {
			rawParams: params,
			tab: tab = SDSC.MainTabPanel.setActiveTab(Ext.apply(tab, {
				viewModel: { data: data }
			})),
			next: this.tabCacheHead
		};
		this.tabCacheHead = t;
		while (t && ++i < this.tabBufferSize) {
			prev = t;
			t = t.next;
		}
		if (i === this.tabBufferSize) {
			while (t) {
				SDSC.MainTabPanel.remove(t.tab);
				t = prev.next = t.next;
			}
		}
		return tab;
	},

	onRender: function () {
		this.redirectTo(Ext.util.History.getHash() || 'slotMachine', true);
		Ext.get('loading').fadeOut({
			duration: 1000
		});
	}

});