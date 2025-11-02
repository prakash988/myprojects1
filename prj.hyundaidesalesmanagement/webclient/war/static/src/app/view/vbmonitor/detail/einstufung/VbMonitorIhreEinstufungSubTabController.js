/**
 * Vb monitor Ihre Einstufung sub tab Controller
 *
 * @author solan
 * @since 02-Apr-19
 */
Ext.define('HDSM.view.vbmonitor.detail.einstufung.VbMonitorIhreEinstufungSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.hdsmVbMonitorIhreEinstufungSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.ComponentConstants',
		'Ext.util.Format',
		'HDSM.EnumMetadata',
		'HDSM.i18n'
	],

	uses: [
		'Ext.form.field.Radio'
	],

	onRefresh: function () {
		const me = this;
		const vm = this.getViewModel();
		const view = this.getView();
		// (re)draw Volumenbonus table
		const jvzFieldset = view.lookupReference('jvzFieldset');
		const bonusFieldset = view.lookupReference('bonusFieldset');
		jvzFieldset.removeAll();
		bonusFieldset.removeAll();
		const einstufungData = vm.get('einstufungData');
		if (einstufungData) {
			jvzFieldset.fireEvent('drawTable', jvzFieldset, einstufungData.vbMonitorJvzStufe.vbMonitorJvzStufe.length);
			bonusFieldset.fireEvent('drawTable', bonusFieldset, einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList.length);
			const columnCount = einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList.length;
			this.createFormulasForBonus(columnCount);
			this.addRadioButtons(einstufungData.vbMonitorPeriods);
		}
	},

	/**
	 * on change checkBox value
	 */
	onChangeCheckBox: function (checkBox, newValue, oldValue) {
		const vm = this.getViewModel();
		if (newValue) {
			vm.set('isCheckIsMessung', newValue);
		} else {
			vm.set('isCheckIsMessung', newValue);
			vm.set('activeQuartal', -1);
			this.unCheckAllRadioButtons();
		}
	},

	unCheckAllRadioButtons: function () {
		const vm = this.getViewModel();
		const view = this.getView();
		const periods = vm.get('einstufungData.vbMonitorPeriods');
		for (let i = 0; i < periods.length; i++) {
			view.lookupReference('rF' + i).setValue(false);
		}
	},

	createFormulasForBonus: function (columnCount) {
		const vm = this.getViewModel();
		const formulas = vm.getFormulas() || {};
		const zielName = 'ziel';
		const istName = 'ist';
		const erreichungName = 'erreichung';
		const zielLabel = HDSM.i18n.text.ZIEL;
		const istLabel = HDSM.i18n.text.IST;
		const erreichungLabel = HDSM.i18n.text.ERREICHUNG;
		/** @type {HDSM.vbmonitor.VbMonitorOTO} */
		const einstufungData = vm.get('einstufungData');
		const rowsCount = einstufungData.vbMonitorJvzStufe.vbMonitorJvzStufe.length;
		// i = index of column - 0 - 5
		for (let i = 0; i < columnCount; i++) {
			formulas[zielName + i] = this.createFormulaForBonusRow(i, zielName, false);
			formulas[istName + i] = this.createFormulaForBonusRow(i, istName, false);
			formulas[erreichungName + i] = this.createFormulaForBonusRow(i, erreichungName, false);
			formulas['labelRowCls' + i] = this.createFormulaForBonusRowCls(i, false, false);
			formulas['valueRowCls' + i] = this.createFormulaForBonusRowCls(i, true, false);
			formulas['istBonusValueRowCls' + i] = this.createFormulaForBonusRowCls(i, true, false, ['istBonusValue']);
			formulas['arrowRowCls' + i] = this.createFormulaForBonusRowCls(i, true, true);
			formulas['zielLabel' + i] = this.createFormulaForBonusRow(i, zielLabel, true);
			formulas['istLabel' + i] = this.createFormulaForBonusRow(i, istLabel, true);
			formulas['erreichungLabel' + i] = this.createFormulaForBonusRow(i, erreichungLabel, true);
			formulas['jvzRow' + i] = this.createFormulaForJvzRow(i);
			// // j = row for under bonus arrows
			for (let j = 0; j < columnCount - 2; j++) {
				formulas['underLeft' + j + i] = this.createFormulaForUnderBonus(j, i, true, columnCount - 2, false);
				formulas['underRight' + j + i] = this.createFormulaForUnderBonus(j, i, false, columnCount - 2, false);
				formulas['underLeftValueLvl' + j + i] = this.createFormulaForUnderBonus(j, i, true, columnCount - 2, true);
			}
			// k = row in  table of Bonus data - 0 - 10
			for (let k = 0; k < rowsCount; k++) {
				formulas['rowBonusCls' + k + i] = this.createFormulaForBonusRowDataCls(k, i);
			}
		}

		for (let r = 0; r < einstufungData.vbMonitorPeriods.length; r++) {
			formulas['radioMessungR' + r + 'Behavior'] = this.createFormulaForRadioButtons(r);
		}

		vm.setFormulas(formulas);
	},

	createFormulaForRadioButtons: function (index) {
		return {
			bind: {
				isCheckIsMessung: '{isCheckIsMessung}',
				periods: '{einstufungData.vbMonitorPeriods}'
			},
			get: (data) => {
				let behavior = BC.utils.BehaviorUtils.behaviors.DISABLED;
				if (data.isCheckIsMessung && data.periods[index] && data.periods[index].istAktiv) {
					behavior = BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return behavior;
			}
		}
	},

	createFormulaForJvzRow: function (row) {
		return {
			bind: {
				activeQuartal: '{activeQuartal}',
				rowIndexToSelect: '{einstufungData.rowIndexToSelect}'
			},
			get: (data) => {
				let value = '';

				if (data.activeQuartal >= 0 && data.rowIndexToSelect) {
					value += 'blue-grid-field-' + (row % 2 ? 'odd' : 'even');
					if (row === data.rowIndexToSelect) {
						value += '-activeRow';
					}
				} else if (data.activeQuartal === -1) {
					value += 'blue-grid-field-' + (row % 2 ? 'odd' : 'even');
				}
				return value;
			}
		}
	},

	createFormulaForBonusRowDataCls: function (row, col) {
		return {
			bind: {
				activeQuartal: '{activeQuartal}',
				dataForAboveHeader: '{einstufungData.vbMonitorPeriods}',
				rowIndexToSelect: '{einstufungData.rowIndexToSelect}',
				list: '{einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList}'
			},
			get: (data) => {
				let value = '';

				if (data.dataForAboveHeader && data.activeQuartal >= 0 && data.rowIndexToSelect) {
					value = (data.list[col].color === HDSM.EnumMetadata.vbmonitor.VbMonitorColor.constants.BLUE.name ?
						'blue' : 'orange') + '-grid-field-' + (row % 2 ? 'odd' : 'even');
					if (row === data.rowIndexToSelect && col === data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect) {
						value = 'green-grid-field';
					} else if (row === data.rowIndexToSelect) {
						value += '-activeRow';
					} else if (col === data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect) {
						value += '-activeCol';
					}
				} else if (data.dataForAboveHeader && data.activeQuartal === -1) {
					value = (data.list[col].color === HDSM.EnumMetadata.vbmonitor.VbMonitorColor.constants.BLUE.name ?
						'blue' : 'orange') + '-grid-field-' + (row % 2 ? 'odd' : 'even');
				}
				return value;
			}
		}
	},

	/**
	 * Create formula for rows above bonus
	 * @param index
	 * @param name
	 * @param isLabel
	 * @returns {{bind: {activeQuartal: string, dataForAboveHeader: string}, get: (function(*): string)}}
	 */
	createFormulaForBonusRow: function (index, name, isLabel) {
		const me = this;
		return {
			bind: {
				activeQuartal: '{activeQuartal}',
				dataForAboveHeader: '{einstufungData.vbMonitorPeriods}'
			},
			get: (data) => {
				let value = '';
				if (data.dataForAboveHeader && data.activeQuartal >= 0) {
					if (isLabel) {
						if (name === HDSM.i18n.text.ERREICHUNG) {
							value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ? name : '';
						} else {
							value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ?
								name + ' ' + data.dataForAboveHeader[data.activeQuartal].kurzname : '';
						}
					} else {
						if (name === 'erreichung') {
							value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ?
								me.onRendererFormatValueToPercent(
									data.dataForAboveHeader[data.activeQuartal].zielErreichungInPercent ?
										data.dataForAboveHeader[data.activeQuartal].zielErreichungInPercent : 0
								) : '';
						} else if (name === 'ist') {
							value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ?
								data.dataForAboveHeader[data.activeQuartal].reachedSales : '';
						} else {
							value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ?
								data.dataForAboveHeader[data.activeQuartal].targetSales : '';
						}
					}
				}
				return value;
			}
		}
	},

	/**
	 * Create formula for under bonus rows,
	 * @param row index
	 * @param col index
	 * @param isLeft is left (true) or right (false)
	 * @param idxLastColumn last column index
	 * @param isValue is value (true) or cls (false)
	 * @returns {{bind: {activeQuartal: string, dataForAboveHeader: string}, get: (function(*): string)}}
	 */
	createFormulaForUnderBonus: function (row, col, isLeft, idxLastColumn, isValue) {
		return {
			bind: {
				activeQuartal: '{activeQuartal}',
				dataForAboveHeader: '{einstufungData.vbMonitorPeriods}'
			},
			get: (data) => {
				let value = '';
				if (data.dataForAboveHeader && data.activeQuartal >= 0) {
					const indexOfArrow = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect;
					//  1.)  r < iLC - A
					if (row < idxLastColumn - indexOfArrow) {
						// 2.1)  je indexStlpca vecsi rovny ako activeQuartal.bonusColumn a mensi abo rovny idxLastColumn
						if (col > indexOfArrow && col <= idxLastColumn) {
							// 3.)  S-a-r => v === 0 || -1 is green, v === 1 is arrow else ' '
							if (col - indexOfArrow - row === 1) {
								if (isLeft) {
									if (isValue) {
										value = '+ ' + (data.dataForAboveHeader[data.activeQuartal].steigernAufList.length > 0 ?
											data.dataForAboveHeader[data.activeQuartal].steigernAufList[row].targetSales : 0);
									} else {
										value = 'jvz-field bgwhite-arrow-right';
									}
								}
							} else if (col - indexOfArrow - row <= 0 && isValue === false) {
								value = 'jvz-field';
							}
							// 2.2) ak je indexStlpca rovnaky ako index sipky
						} else if (col === indexOfArrow && isValue === false) {
							// border for column
							if (row === idxLastColumn - indexOfArrow - 1) {
								if (isLeft) {
									value = 'field-active-index-last-left field-active-index';
								} else {
									value = 'field-active-index-last-right field-active-index';
								}
							} else {
								if (isLeft) {
									value = 'field-active-index-not-last-left field-active-index';
								} else {
									value = 'field-active-index-not-last-right field-active-index';
								}
							}
						}
					}
				}
				return value;
			}
		}
	},

	/**
	 * Create formula for bonus
	 * @param index of active column
	 * @param last is last row with border bottom
	 * @param arrow is arrow row
	 * @returns {{bind: {activeQuartal: string, dataForAboveHeader: string}, get: (function(*): string)}}
	 */
	createFormulaForBonusRowCls: function (index, last, arrow) {
		return {
			bind: {
				activeQuartal: '{activeQuartal}',
				dataForAboveHeader: '{einstufungData.vbMonitorPeriods}'
			},
			get: (data) => {
				let value = '';
				if (data.dataForAboveHeader && data.activeQuartal >= 0) {
					if (arrow) {
						value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ? 'arrow-down' : '';
					} else {
						value = data.dataForAboveHeader[data.activeQuartal].columnIndexToSelect === index ? 'field-above-header-one-field' : '';
						value += last ? '-last' : '';
					}
				}
				return value;
			}
		}
	},

	/**
	 * On check radio field
	 * @param radioField
	 * @param isNewValue
	 * @param isOldValue
	 */
	onCheck: function (radioField, isNewValue, isOldValue) {
		const vm = this.getViewModel();
		const periods = vm.get('einstufungData.vbMonitorPeriods');
		const itemId = radioField.getItemId();
		if (isNewValue) {
			for (let i = 0; i < periods.length; i++) {
				if (itemId === 'r' + i) {
					vm.set('activeQuartal', i);
				}
			}
		}
	},

	/**
	 * Get jvz list for row
	 * @param row
	 * @returns {*} list
	 */
	getJvzDataForRow: function (row) {
		const vm = this.getViewModel();
		/** @type {HDSM.vbmonitor.VbMonitorOTO} */
		const einstufungData = vm.get('einstufungData');
		return einstufungData.vbMonitorJvzStufe.vbMonitorJvzStufe[row];
	},

	/**
	 * Get bonus header data
	 * @returns {*}
	 */
	getBunusHeaderLength: function () {
		const vm = this.getViewModel();
		/** @type {HDSM.vbmonitor.VbMonitorOTO} */
		const einstufungData = vm.get('einstufungData');
		return einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList.length;
	},

	/**
	 * Get Count row in Column of Bonus data
	 * @param column
	 * @returns {*}
	 */
	getRowsInColumnBonusData: function (column) {
		const vm = this.getViewModel();
		/** @type {HDSM.vbmonitor.VbMonitorOTO} */
		const einstufungData = vm.get('einstufungData');
		return einstufungData.vbMonitorErreichungStufe.vbMonitorErreichungStufeColumnList[column];
	},

	/**
	 * Format value to percent
	 * @param value
	 * @returns {string|*}
	 */
	onRendererFormatValueToPercent: function (value) {
		if (Ext.isEmpty(value)) {
			return '0,00 %';
		}
		return Ext.util.Format.number(value, BC.utils.ComponentConstants.numberFormat.decimalPercent);

	},

	addRadioButtons: function (data) {
		const view = this.getView();
		const radioButtonsContainer = view.lookupReference('radioButtonsContainer');
		if (data && radioButtonsContainer) {
			data.forEach((item, idx) => {
				radioButtonsContainer.add(
					{
						xtype: 'radiofield',
						boxLabel: item.name,
						reference: `rF${idx}`,
						itemId: `r${idx}`,
						name: 'istMessung',
						listeners: {
							change: 'onCheck',
						},
						bind: {
							behavior: '{' + `radioMessungR${idx}` + 'Behavior}'
						}
					},
				)
			})
		}
	}
});
