Ext.define("Ext.locale.de_DE.grid.LockedGrid", {
	override: "Ext.grid.LockedGrid",

	config: {
		columnMenu: {
			items: {
				region: {
					text: 'Region'
				}
			}
		},
		regions: {
			left: {
				menuLabel: 'Verschlossen (Links)'
			},
			center: {
				menuLabel: 'Freigeschaltet'
			},
			right: {
				menuLabel: 'Verschlossen (Recht)'
			}
		}
	}
});