/**
 *
 */
package com.traffsys.entity;

/**
 * @author Nikhil Sharma
 * @Date : 25-Apr-2019
 * @Description :
 */
public class ReportModel {
	int Fatal = 0;
	int Major = 0;
	int Minor = 0;
	int NoInjury = 0;

	public int getFatal() {
		return Fatal;
	}

	public int getMajor() {
		return Major;
	}

	public int getMinor() {
		return Minor;
	}

	public int getNoInjury() {
		return NoInjury;
	}

	public void setFatal(int fatal) {
		Fatal = fatal;
	}

	public void setMajor(int major) {
		Major = major;
	}

	public void setMinor(int minor) {
		Minor = minor;
	}

	public void setNoInjury(int noInjury) {
		NoInjury = noInjury;
	}

}
