package com.alodiga.rfidscanner.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.alodiga.rfidscanner.domain.Client} entity. This class is used
 * in {@link com.alodiga.rfidscanner.web.rest.ClientResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /clients?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClientCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter nameClient;

    private IntegerFilter devicesAsociated;

    private Boolean distinct;

    public ClientCriteria() {}

    public ClientCriteria(ClientCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.nameClient = other.nameClient == null ? null : other.nameClient.copy();
        this.devicesAsociated = other.devicesAsociated == null ? null : other.devicesAsociated.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ClientCriteria copy() {
        return new ClientCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNameClient() {
        return nameClient;
    }

    public StringFilter nameClient() {
        if (nameClient == null) {
            nameClient = new StringFilter();
        }
        return nameClient;
    }

    public void setNameClient(StringFilter nameClient) {
        this.nameClient = nameClient;
    }

    public IntegerFilter getDevicesAsociated() {
        return devicesAsociated;
    }

    public IntegerFilter devicesAsociated() {
        if (devicesAsociated == null) {
            devicesAsociated = new IntegerFilter();
        }
        return devicesAsociated;
    }

    public void setDevicesAsociated(IntegerFilter devicesAsociated) {
        this.devicesAsociated = devicesAsociated;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ClientCriteria that = (ClientCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(nameClient, that.nameClient) &&
            Objects.equals(devicesAsociated, that.devicesAsociated) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nameClient, devicesAsociated, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClientCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (nameClient != null ? "nameClient=" + nameClient + ", " : "") +
            (devicesAsociated != null ? "devicesAsociated=" + devicesAsociated + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
